import { useState, type MouseEvent } from "react";
import { cn } from "@/lib/utils";
import { CodeHighlight } from "./code-highlight";

// Row by row, so line N of one side is the counterpart of line N of the other. Blank rows keep them aligned.
const react = `export function SaveButton() {
  const [saving, setSaving] = useState(false)

  return (
    <Button
      variant="outline"
      size="lg"
      disabled={saving}
      onClick={() => setSaving(true)}
    >
      Save changes
    </Button>
  )
}`;

const kotlin = `@Composable fun SaveButton() {
    var saving by remember { mutableStateOf(false) }


    Button(
        variant = ButtonVariant.Outline,
        size = ButtonSize.Large,
        enabled = !saving,
        onClick = { saving = true },
    ) {
        Text("Save changes")
    }

}`;

const pairs = [
  { row: 0, label: "Component", note: "A function component becomes a @Composable function." },
  { row: 1, label: "State", note: "useState becomes remember { mutableStateOf() }. Assigning the value updates the UI." },
  { row: 5, label: "variant", note: 'The same variant names, as an enum: "outline" becomes ButtonVariant.Outline.' },
  { row: 6, label: "size", note: 'The same sizes, as an enum: "lg" becomes ButtonSize.Large.' },
  { row: 7, label: "disabled", note: "The flag is the other way round: disabled={saving} becomes enabled = !saving." },
  { row: 8, label: "onClick", note: "onClick keeps its name and takes a Kotlin lambda." },
  { row: 10, label: "children", note: "Children become a trailing content block, with Text for plain text." },
];

const LINE = 24; // px, matches leading-6
const PAD = 16; // px, matches py-4
const lineAt = (code: string, row: number) => code.split("\n")[row].trim();

function Side({
  title,
  code,
  lang,
  row,
  onRow,
  className,
}: {
  title: string;
  code: string;
  lang: "tsx" | "kotlin";
  row: number;
  onRow: (row: number) => void;
  className?: string;
}) {
  function onMouseMove(event: MouseEvent<HTMLDivElement>) {
    const top = event.currentTarget.getBoundingClientRect().top;
    onRow(Math.floor((event.clientY - top - PAD) / LINE));
  }

  return (
    <div className={cn("min-w-0", className)}>
      <div className="border-b px-4 py-2.5 font-mono text-xs text-muted-foreground max-lg:hidden">{title}</div>
      <div className="overflow-x-auto" onMouseMove={onMouseMove}>
        <div className="relative min-w-max py-4">
          {/* Always on a paired row, so it only ever slides between pairs, never to an empty state. */}
          <div
            aria-hidden
            className="absolute inset-x-0 top-4 h-6 bg-foreground/[0.07] transition-transform duration-150 ease-out motion-reduce:transition-none"
            style={{ transform: `translateY(${row * LINE}px)` }}
          />
          <CodeHighlight
            code={code}
            lang={lang}
            className="relative px-4 font-mono text-[13px] leading-6 lg:text-sm [&_pre]:!bg-transparent [&_pre]:leading-6"
          />
        </div>
      </div>
    </div>
  );
}

const sides = [
  { key: "react", title: "React · shadcn/ui", tab: "React", code: react, lang: "tsx" },
  { key: "kotlin", title: "Kotlin · KomoUI", tab: "Kotlin", code: kotlin, lang: "kotlin" },
] as const;

export function Compare() {
  const [active, setActive] = useState(0);
  // Below 1024px only one side fits, so the reader switches between them.
  const [side, setSide] = useState<"react" | "kotlin">("kotlin");
  const pair = pairs[active];

  // Rows without a counterpart (blank lines, brackets) keep the current pair instead of clearing it.
  const onRow = (row: number) => {
    const index = pairs.findIndex((p) => p.row === row);
    if (index !== -1) setActive(index);
  };

  return (
    <section id="compare" className="px-4 py-24 md:px-6">
      <div className="mx-auto max-w-6xl">
        <h2 className="text-3xl font-[560] tracking-[-0.03em] md:text-4xl">If you know shadcn/ui, you know KomoUI</h2>
        <p className="mt-4 max-w-2xl text-lg text-muted-foreground">
          Here is the same button in React and in Kotlin. Select a prop to see how it carries over.
        </p>

        <div className="mt-10 flex gap-2 max-lg:-mx-4 max-lg:scroll-px-4 max-lg:overflow-x-auto max-lg:px-4 max-lg:pb-1 lg:flex-wrap [scrollbar-width:none]">
          {pairs.map(({ label }, i) => (
            <button
              key={label}
              type="button"
              aria-pressed={i === active}
              onClick={(event) => {
                setActive(i);
                // The chip row scrolls sideways on phones; keep the tapped chip fully visible.
                event.currentTarget.scrollIntoView({ block: "nearest", inline: "nearest", behavior: "smooth" });
              }}
              onMouseEnter={() => setActive(i)}
              onFocus={() => setActive(i)}
              className={cn(
                "flex h-9 shrink-0 items-center rounded-full border px-3.5 font-mono text-xs transition-[color,background-color,transform] duration-150 active:scale-[0.97]",
                i === active
                  ? "border-foreground bg-foreground text-background"
                  : "text-muted-foreground hover:text-foreground",
              )}
            >
              {label}
            </button>
          ))}
        </div>

        {/* Phones: the selected pair, both lines together, so the comparison needs no scrolling. */}
        <div aria-live="polite" className="mt-4 rounded-xl border bg-card p-4 lg:hidden">
          {sides.map(({ key, tab, code, lang }) => (
            <div key={key} className="flex items-baseline gap-3 py-1">
              <span className="w-12 shrink-0 text-xs text-muted-foreground">{tab}</span>
              <CodeHighlight
                code={lineAt(code, pair.row)}
                lang={lang}
                // Wrap, so no line needs a scroll box. The second class reaches Shiki's <pre>.
                className="min-w-0 whitespace-pre-wrap font-mono text-[13px] [overflow-wrap:anywhere] [&_pre]:!bg-transparent [&_pre]:whitespace-pre-wrap [&_.line]:!px-0"
              />
            </div>
          ))}
          <p className="mt-3 border-t pt-3 text-sm text-muted-foreground">{pair.note}</p>
        </div>

        <div className="mt-4 overflow-hidden rounded-xl border bg-card shadow-sm">
          <div className="flex border-b p-1.5 lg:hidden">
            {sides.map(({ key, tab }) => (
              <button
                key={key}
                type="button"
                aria-pressed={side === key}
                onClick={() => setSide(key)}
                className={cn(
                  "h-8 flex-1 rounded-md text-sm transition-colors",
                  side === key ? "bg-muted text-foreground" : "text-muted-foreground",
                )}
              >
                {tab}
              </button>
            ))}
          </div>
          <div className="grid lg:grid-cols-2 lg:divide-x">
            {sides.map(({ key, title, code, lang }) => (
              <Side
                key={key}
                title={title}
                code={code}
                lang={lang}
                row={pair.row}
                onRow={onRow}
                className={side === key ? undefined : "max-lg:hidden"}
              />
            ))}
          </div>
          <p aria-live="polite" className="border-t px-4 py-3 text-sm text-muted-foreground max-lg:hidden">
            {pair.note}
          </p>
        </div>
      </div>
    </section>
  );
}
