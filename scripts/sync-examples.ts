// Copies each example .kt file into the MDX fences marked example="<page>/<variant>".
//   bun scripts/sync-examples.ts           rewrite the blocks
//   bun scripts/sync-examples.ts --check   write nothing, exit 1 on any problem
import { existsSync, readdirSync, readFileSync, writeFileSync } from "node:fs";
import { join } from "node:path";

const DOCS_DIR = "content/docs";
const EXAMPLES_DIR = "previews/src/commonMain/kotlin/examples";
const FENCE = /^(\s*)(`{3,}|~{3,})(.*)$/;

// build-previews.ts demands this exact line, so --check must too.
const packageLine = (id: string) => `package examples.${id.replaceAll("/", ".").replaceAll("-", "_")}`;

/** Example id to block content; null when the file's first line is not its `packageLine`. */
export type Examples = Map<string, string | null>;

export function loadExamples(dir: string): Examples {
  const examples: Examples = new Map();
  if (!existsSync(dir)) return examples;
  const files = readdirSync(dir, { recursive: true, encoding: "utf8" });
  for (const file of files.filter((f) => f.endsWith(".kt")).sort()) {
    const id = file.slice(0, -".kt".length);
    const [first, ...rest] = readFileSync(join(dir, file), "utf8").split(/\r?\n/);
    while (rest.length && !rest[0].trim()) rest.shift();
    while (rest.length && !rest[rest.length - 1].trim()) rest.pop();
    examples.set(id, first === packageLine(id) ? rest.join("\n") : null);
  }
  return examples;
}

/** Pure transform of one MDX page. `stale` blocks are fixed in `output`; `problems` cannot be. */
export function syncMdx(source: string, file: string, examples: Examples) {
  // Each line keeps its own ending, so CRLF and mixed files survive untouched.
  const lines = source.match(/[^\n]*\n|[^\n]+$/g) ?? [];
  const text = lines.map((line) => line.replace(/\r?\n$/, ""));
  const prose = [...text]; // code lines get blanked, so a <Preview> shown as code is ignored
  const output: string[] = [];
  const used = new Set<string>();
  const stale: string[] = [];
  const problems: string[] = [];
  let unterminated = false;

  for (let start = 0; start < lines.length; start++) {
    const open = FENCE.exec(text[start]);
    if (!open || (open[2][0] === "`" && open[3].includes("`"))) {
      output.push(lines[start]);
      continue;
    }
    const [, indent, marker, meta] = open;
    const closing = new RegExp(`^\\s*${marker[0]}{${marker.length},}\\s*$`);
    let end = start + 1;
    while (end < text.length && !closing.test(text[end])) end++;
    prose.fill("", start, end + 1);
    const at = `${file}:${start + 1}`;
    if (end === text.length) {
      problems.push(`${at}: unterminated code fence, file left unchanged`);
      unterminated = true;
      break;
    }

    let body = lines.slice(start + 1, end);
    const id = /(?:^|\s)example="([^"]*)"/.exec(meta)?.[1];
    if (id !== undefined) {
      used.add(id);
      const path = `${EXAMPLES_DIR}/${id}.kt`;
      const code = examples.get(id);
      if (code === undefined) {
        problems.push(`${at}: block example="${id}" names a missing file ${path}`);
      } else if (code !== null) {
        const expected = code ? code.split("\n").map((l) => l && indent + l) : [];
        const actual = text.slice(start + 1, end);
        if (expected.join("\n") !== actual.join("\n")) {
          // An opener inside the old block means its closing fence is probably missing.
          const swallowed = actual.some((line) => {
            const inner = FENCE.exec(line);
            return inner?.[2].startsWith(marker) && inner[3].trim() && !expected.includes(line);
          });
          if (expected.some((line) => closing.test(line))) {
            problems.push(`${at}: ${path} has a line that would close this block, use a longer fence`);
          } else if (swallowed) {
            problems.push(`${at}: block example="${id}" contains another code fence, is its closing fence missing?`);
          } else {
            stale.push(`${at}: block example="${id}" differs from ${path}`);
            const eol = lines[start].slice(text[start].length);
            body = expected.map((line) => line + eol);
          }
        }
      }
    }
    output.push(lines[start], ...body, lines[end]);
    start = end;
  }

  const outside = prose.join("\n");
  for (const { 0: tag, index } of outside.matchAll(/<Preview\b[^>]*>/g)) {
    if (!/\slive(?:=\{true\})?(?=[\s/>])/.test(tag.replace(/"[^"]*"/g, '""'))) continue;
    const id = `${/\sname="([^"]*)"/.exec(tag)?.[1]}/${/\svariant="([^"]*)"/.exec(tag)?.[1]}`;
    if (!examples.has(id)) {
      const line = outside.slice(0, index).split("\n").length;
      problems.push(`${file}:${line}: live preview "${id}" has no file ${EXAMPLES_DIR}/${id}.kt`);
    }
  }

  return { output: unterminated ? source : output.join(""), used, stale, problems };
}

export function sync({ root, check }: { root: string; check: boolean }) {
  const examples = loadExamples(join(root, EXAMPLES_DIR));
  const used = new Set<string>();
  const problems: string[] = [];
  const written: string[] = [];
  const pages = readdirSync(join(root, DOCS_DIR), { recursive: true, encoding: "utf8" });
  for (const page of pages.filter((f) => f.endsWith(".mdx")).sort()) {
    const file = `${DOCS_DIR}/${page}`;
    const source = readFileSync(join(root, file), "utf8");
    const result = syncMdx(source, file, examples);
    for (const id of result.used) used.add(id);
    if (check) problems.push(...result.stale);
    problems.push(...result.problems);
    if (!check && result.output !== source) {
      writeFileSync(join(root, file), result.output);
      written.push(file);
    }
  }
  for (const [id, code] of examples) {
    const path = `${EXAMPLES_DIR}/${id}.kt`;
    if (code === null) problems.push(`${path}: first line must be "${packageLine(id)}"`);
    // Homepage tiles live in showcase/ and are shown as screenshots, not MDX blocks.
    if (!used.has(id) && !id.startsWith("showcase/")) problems.push(`${path}: no MDX block uses this file (example="${id}")`);
  }
  return { problems, written };
}

if (import.meta.main) {
  const check = process.argv.includes("--check");
  const { problems, written } = sync({ root: join(import.meta.dirname, ".."), check });
  for (const file of written) console.log(`updated ${file}`);
  for (const problem of problems) console.error(problem);
  if (problems.length) {
    console.error(`${problems.length} example problem(s)${check ? ". `bun scripts/sync-examples.ts` rewrites stale blocks." : ""}`);
    process.exitCode = 1;
  }
}
