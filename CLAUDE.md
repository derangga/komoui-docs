# komoui-docs

Docs site for [KomoUI](https://github.com/derangga/komoui), a Compose Multiplatform UI library for Android, iOS, desktop and web, inspired by shadcn/ui. Live at komoui.site. Most work here is writing or updating component docs.

## Stack

TanStack Start, Fumadocs, Tailwind 4, Bun. Deployed to Cloudflare Workers; every page is prerendered at build time.

## Where things live

- `content/docs/`: all docs content. The file path is the URL, so `content/docs/components/date-picker.mdx` serves `/docs/components/date-picker`.
- `content/docs/**/meta.json`: sidebar order. A page not listed there is missing from the sidebar.
- `content/docs/components.mdx`: the grid of cards on `/docs/components`.
- `src/components/mdx/mdx-components.tsx`: components available in MDX without imports.
- `src/routes/docs/$.tsx`: renders every docs page and its SEO tags (via `src/lib/seo.ts`).

## Writing docs

Use the `write-compose-docs` skill for component pages. It has the MDX template, the Kotlin example rules, and the steps for adding a new component. `content/docs/components/button.mdx` is a good reference page.

## Live previews

`<Preview live />` runs a Compose wasmJs example in an iframe. The Accordion, Alert, Alert Dialog, Avatar, Badge, Button, Calendar, Card, Carousel, Chart, Checkbox, Collapsible, Combobox, Data Table, Date Picker, Dialog, Drawer, Dropdown Menu, Input, Input OTP, Popover, Progress, Radio Group, Select, Skeleton, Slider, Sonner, Spinner, Switch and Tabs pages use it; other pages show images.

- One example per file: `previews/src/commonMain/kotlin/examples/<page>/<variant>.kt`, with its own `package` and a `fun Example()`.
- The preview host centers the example with 16 dp padding, so don't add a wrapper just for layout. A full-size `Column` still needs `verticalArrangement = Arrangement.Center`, or its content sits at the top.
- The preview box is 350 px tall and clips. Set `height={...}` on `<Preview>` when the example, including its expanded state, is taller.
- A fence with `example="<page>/<variant>"` is generated from that file. Edit the `.kt` file, then run `bun run sync`. Don't edit the block.
- The homepage wall shows screenshots of the examples listed in `src/components/home/tiles.ts`, committed in `public/home/tiles/`. After changing one of them, run `bun run previews` and then `bun run tiles`, which uses your installed Chrome. Examples in `showcase/` exist only for the wall and need no MDX block.
- `bun run previews` compiles the examples into `public/previews/`. It needs a JDK: `JAVA_HOME` (set inside `nix develop`, which `flake.nix` defines), or Android Studio's bundled one in `~/Applications`. Without it, `bun run dev` shows a failure message instead of the preview.

## Verify

```bash
bun run build      # must pass; checks example blocks, builds the search index, sitemap and llms.txt
bunx tsc --noEmit
bun run test       # sync script
```

There is no linter. `bun run build` needs no JDK and does not compile Kotlin; run `bun run previews` after changing an example.

## Rules

- URLs are indexed by Google. Don't rename or move content files without adding a 301 in `public/_redirects`.
- Don't edit `src/routeTree.gen.ts`; it is generated.
- Deploy only with `bun run deploy`, from a full git clone: it builds the previews first, and sitemap `lastmod` dates come from git history. A bare `wrangler deploy` publishes missing or stale previews. CI is the exception: `.github/workflows/ci.yml` runs the same steps one by one and restores `public/previews` from a cache keyed on its inputs.
