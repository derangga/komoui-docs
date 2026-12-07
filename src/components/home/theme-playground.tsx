import { Link } from "@tanstack/react-router";
import { LivePreview } from "@/components/mdx/live-preview";
import { CodeHighlight } from "./code-highlight";

// Shows how the playground in the preview is wired. The example itself is previews/.../showcase/theme-playground.kt.
const snippet = `KomoTheme(
    isDarkTheme = dark,
    komoLightColors = VioletLight,
    komoDarkColors = VioletDark,
    komoRadius = Rounded,
) {
    // your screen
}`;

const linkClass = "text-foreground underline underline-offset-4";

export function ThemePlayground() {
  return (
    <section id="theme" className="px-4 py-24 md:px-6">
      <div className="mx-auto max-w-6xl">
        <h2 className="text-3xl font-[560] tracking-[-0.03em] md:text-4xl">
          Compose Multiplatform components for Android, iOS, Desktop and Web
        </h2>
        <p className="mt-4 max-w-2xl text-lg text-muted-foreground">
          KomoUI is an open-source Kotlin Multiplatform library inspired by shadcn/ui. One <code>KomoTheme</code> call
          sets its colors and corner radius. Pick a palette and a radius below. To see dark mode, use the theme toggle
          in the header.
        </p>

        <div className="mt-10 grid items-start gap-6 lg:grid-cols-[3fr_2fr]">
          {/* LivePreview brings its own margin and a smaller radius; match the snippet card beside it. */}
          <div className="[&>div]:my-0 [&>div]:rounded-xl">
            <LivePreview id="showcase/theme-playground" height={430} />
          </div>

          <div>
            <div className="overflow-hidden rounded-xl border bg-card shadow-sm">
              <div className="border-b px-4 py-2.5 font-mono text-xs text-muted-foreground">Kotlin · KomoUI</div>
              <div className="overflow-x-auto">
                <CodeHighlight
                  code={snippet}
                  lang="kotlin"
                  className="min-w-max px-4 py-4 font-mono text-[13px] leading-6 lg:text-sm [&_pre]:!bg-transparent [&_pre]:leading-6"
                />
              </div>
            </div>
            <p className="mt-4 text-sm text-muted-foreground">
              Colors and radius are plain Kotlin objects, so there is nothing to compile from CSS. Read the{" "}
              <Link to="/docs/$" params={{ _splat: "theming" }} className={linkClass}>
                theming guide
              </Link>
              , or{" "}
              <Link to="/docs/$" params={{ _splat: "tailwind-to-kotlin" }} className={linkClass}>
                convert a shadcn/ui theme
              </Link>{" "}
              to Kotlin.
            </p>
          </div>
        </div>
      </div>
    </section>
  );
}
