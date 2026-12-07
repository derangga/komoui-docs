import { afterEach, expect, test } from "bun:test";
import { mkdirSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from "node:fs";
import { tmpdir } from "node:os";
import { dirname, join } from "node:path";
import { sync, syncMdx } from "./sync-examples";

const EXAMPLES = "previews/src/commonMain/kotlin/examples";
const PAGE = "content/docs/components/button.mdx";

const roots: string[] = [];
afterEach(() => {
  for (const root of roots.splice(0)) rmSync(root, { recursive: true, force: true });
});

function fixture(files: Record<string, string>) {
  const root = mkdtempSync(join(tmpdir(), "sync-examples-"));
  roots.push(root);
  for (const [path, content] of Object.entries(files)) {
    mkdirSync(dirname(join(root, path)), { recursive: true });
    writeFileSync(join(root, path), content);
  }
  return root;
}

const read = (root: string) => readFileSync(join(root, PAGE), "utf8");
const block = (id: string, body: string) => '```kotlin example="' + id + '"\n' + body + "\n```\n";
const UNTOUCHED = "```kotlin\npackage keep.me\n  old   \n```\n";
const kt = "package examples.button.default\n\nimport a.B\n\nfun Example() {}\n\n";

test("rewrites example blocks and leaves other blocks alone", () => {
  const root = fixture({
    [`${EXAMPLES}/button/default.kt`]: kt,
    [PAGE]: `<Preview name="button" variant="default" live />\n\n${block("button/default", "old")}\n${UNTOUCHED}`,
  });
  expect(sync({ root, check: false })).toEqual({ problems: [], written: [PAGE] });
  expect(read(root)).toBe(
    `<Preview name="button" variant="default" live />\n\n${block("button/default", "import a.B\n\nfun Example() {}")}\n${UNTOUCHED}`,
  );
  expect(sync({ root, check: true })).toEqual({ problems: [], written: [] });
});

test("check lists every kind of problem and writes nothing", () => {
  const page = `<Preview\n  name="button"\n  live\n  variant="ghost"\n/>\n<Preview name="button" variant="static" />\n\n${block("button/default", "old")}${block("button/gone", "keep")}`;
  const root = fixture({
    [`${EXAMPLES}/button/default.kt`]: kt,
    [`${EXAMPLES}/button/orphan.kt`]: "package examples.button.orphan\n",
    [PAGE]: page,
  });
  const { problems } = sync({ root, check: true });
  expect(problems).toEqual([
    `${PAGE}:8: block example="button/default" differs from ${EXAMPLES}/button/default.kt`,
    `${PAGE}:11: block example="button/gone" names a missing file ${EXAMPLES}/button/gone.kt`,
    `${PAGE}:1: live preview "button/ghost" has no file ${EXAMPLES}/button/ghost.kt`,
    `${EXAMPLES}/button/orphan.kt: no MDX block uses this file (example="button/orphan")`,
  ]);
  expect(read(root)).toBe(page);

  // Write mode fixes the stale block only, and still reports the rest.
  expect(sync({ root, check: false }).problems).toEqual(problems.slice(1));
  expect(read(root)).toContain(block("button/gone", "keep"));
});

test("a missing examples directory reports and erases nothing", () => {
  const page = block("button/default", "keep");
  const root = fixture({ [PAGE]: page });
  expect(sync({ root, check: false }).problems).toHaveLength(1);
  expect(read(root)).toBe(page);
});

test("an example without a package line is reported, not copied", () => {
  const page = block("button/default", "keep");
  const root = fixture({ [`${EXAMPLES}/button/default.kt`]: "import a.B\n", [PAGE]: page });
  expect(sync({ root, check: false }).problems).toEqual([
    `${EXAMPLES}/button/default.kt: first line must be "package examples.button.default"`,
  ]);
  expect(read(root)).toBe(page);
});

test("requires the exact package line, with LF or CRLF", () => {
  const page = block("button/with-icon", "keep");
  const path = `${EXAMPLES}/button/with-icon.kt`;
  const root = fixture({ [path]: "package examples.button.with-icon\nfun Example() {}\n", [PAGE]: page });
  for (const check of [true, false]) {
    expect(sync({ root, check }).problems).toEqual([
      `${path}: first line must be "package examples.button.with_icon"`,
    ]);
  }
  expect(read(root)).toBe(page);

  writeFileSync(join(root, path), "package examples.button.with_icon\r\nfun Example() {}\r\n");
  expect(sync({ root, check: false }).problems).toEqual([]);
  expect(read(root)).toBe(block("button/with-icon", "fun Example() {}"));
});

const examples = new Map([["a/b", "one\n\ntwo"]]);
const run = (source: string) => syncMdx(source, "x.mdx", examples);

test("keeps CRLF and indentation", () => {
  const source = '  ```kotlin example="a/b"\r\n  old\r\n  ```\r\nend';
  const { output } = run(source);
  expect(output).toBe('  ```kotlin example="a/b"\r\n  one\r\n\r\n  two\r\n  ```\r\nend');
  expect(run(output).stale).toEqual([]);
});

test("never rewrites past a missing closing fence", () => {
  for (const source of [
    `${block("a/b", "old")}\n\`\`\`kotlin example="a/b"\nold\n`,
    `\`\`\`kotlin example="a/b"\nold\n\n## Prose\n\n${block("a/b", "old")}`,
  ]) {
    const result = run(source);
    expect(result.output).toBe(source);
    expect(result.problems).toHaveLength(1);
  }
});

test("handles backticks in code", () => {
  const code = new Map([["a/b", 'val s = """\n```\n"""']]);
  const short = block("a/b", "old");
  expect(syncMdx(short, "x.mdx", code).output).toBe(short);
  expect(syncMdx(short, "x.mdx", code).problems).toHaveLength(1);
  const long = '````kotlin example="a/b"\nold\n````\n';
  expect(syncMdx(long, "x.mdx", code).output).toBe(`\`\`\`\`kotlin example="a/b"\n${code.get("a/b")}\n\`\`\`\`\n`);
});

test("ignores markup shown inside a code block", () => {
  const source = '````mdx\n<Preview name="no" variant="file" live />\n```kotlin example="no/file"\n```\n````\n';
  expect(run(source)).toMatchObject({ output: source, stale: [], problems: [] });
});

test("showcase examples need no MDX block, but still need their package line", () => {
  const root = fixture({
    [`${EXAMPLES}/showcase/payout.kt`]: "package examples.showcase.payout\n\nfun Example() {}\n",
    [`${EXAMPLES}/showcase/bad.kt`]: "fun Example() {}\n",
    [PAGE]: "",
  });
  expect(sync({ root, check: true }).problems).toEqual([
    `${EXAMPLES}/showcase/bad.kt: first line must be "package examples.showcase.bad"`,
  ]);
});
