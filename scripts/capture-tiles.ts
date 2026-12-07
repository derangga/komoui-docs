// Screenshots each homepage tile from the built previews into public/home/tiles/.
// Run `bun run previews` first. Uses the installed Google Chrome, so no browser download.
import { existsSync, mkdirSync, renameSync, rmSync } from "node:fs";
import { join, resolve } from "node:path";
import { chromium } from "playwright";
import { tileImage, tiles } from "../src/components/home/tiles";

const root = resolve(import.meta.dirname, "..");
const previews = join(root, "public/previews");
const out = join(root, "public/home/tiles");
const staging = `${out}.tmp`;
const TIMEOUT_MS = 30_000;

if (!existsSync(join(previews, "index.html"))) throw new Error("public/previews is missing. Run `bun run previews` first.");

const server = Bun.serve({
  port: 0,
  async fetch(req) {
    const path = new URL(req.url).pathname.replace(/\/$/, "/index.html");
    const file = Bun.file(join(root, "public", path));
    return (await file.exists()) ? new Response(file) : new Response("Not found", { status: 404 });
  },
});

// Written to a staging folder and swapped in at the end, so a failed run leaves the old set intact.
rmSync(staging, { recursive: true, force: true });
mkdirSync(join(staging, "home/tiles"), { recursive: true });

const browser = await chromium.launch({ channel: "chrome" });
try {
  const page = await browser.newPage({ viewport: { width: 640, height: 400 }, deviceScaleFactor: 2 });
  // The preview posts its ready message to window.parent, which is the page itself at the top level.
  await page.addInitScript(() => {
    addEventListener("message", (e) => {
      if (e.data === "komo-preview-ready") (window as any).__ready = true;
    });
  });
  for (const { id } of tiles) {
    for (const theme of ["light", "dark"] as const) {
      // A fresh query per shot, so the hash-only theme change still loads a new document.
      await page.goto(`http://localhost:${server.port}/previews/index.html?id=${id}&t=${theme}#${theme}`);
      await page.waitForFunction(() => (window as any).__ready === true, null, { timeout: TIMEOUT_MS }).catch(() => {
        throw new Error(`${id} (${theme}) did not report ready within ${TIMEOUT_MS / 1000}s`);
      });
      // Lets fonts and first-frame animations settle.
      await page.waitForTimeout(600);
      await page.screenshot({ path: join(staging, tileImage(id, theme)), type: "webp", quality: 82 });
      console.log(`captured ${id} ${theme}`);
    }
  }
} finally {
  await browser.close();
  server.stop();
}

rmSync(out, { recursive: true, force: true });
renameSync(join(staging, "home/tiles"), out);
rmSync(staging, { recursive: true, force: true });
