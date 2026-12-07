import { useEffect, useRef, useState, type CSSProperties } from "react";
import { Link } from "@tanstack/react-router";
import { ChevronLeft, ChevronRight } from "lucide-react";
import { Button } from "@/components/ui/button";
import { Dialog, DialogContent, DialogDescription, DialogTitle } from "@/components/ui/dialog";
import { LivePreview } from "@/components/mdx/live-preview";
import componentsMeta from "../../../content/docs/components/meta.json";
import { tileImage, tiles } from "./tiles";

// Durations differ so the columns never line up; the last two are hidden below 1024px.
const COLUMNS = [
  { duration: 80, down: false },
  { duration: 105, down: true },
  { duration: 90, down: false },
  { duration: 115, down: true },
  { duration: 95, down: false },
];
// Half a column must outrun the hero plus the 30% overhang on each side, or the loop shows a gap.
const PER_COLUMN = 12;

// Step 3 is coprime with the tile count, so a column never repeats a tile; the offset keeps neighbours apart.
const columnTiles = (column: number) =>
  Array.from({ length: PER_COLUMN }, (_, k) => (column * 9 + k * 3) % tiles.length);

// Only the first appearance of each tile is a tab stop; repeats are aria-hidden like the loop copies.
const seen = new Set<number>();
const WALL = COLUMNS.map((_, column) =>
  columnTiles(column).map((index) => {
    const first = !seen.has(index);
    seen.add(index);
    return { index, first };
  }),
);

function Tile({ index, hidden, onOpen }: { index: number; hidden: boolean; onOpen: (index: number) => void }) {
  const { id, label } = tiles[index];
  return (
    <button
      type="button"
      className="wall-tile"
      style={{ "--light": `url(${tileImage(id, "light")})`, "--dark": `url(${tileImage(id, "dark")})` } as CSSProperties}
      aria-label={hidden ? undefined : `Open ${label} example`}
      aria-hidden={hidden || undefined}
      tabIndex={hidden ? -1 : undefined}
      onClick={() => onOpen(index)}
    />
  );
}

function rise(delay: number, px: number, duration = 500) {
  return { "--delay": `${delay}ms`, "--rise": `${px}px`, "--dur": `${duration}ms` } as CSSProperties;
}

export function Wall() {
  const heroRef = useRef<HTMLElement>(null);
  const [offscreen, setOffscreen] = useState(false);
  const [index, setIndex] = useState(0);
  // Kept apart from the index so the dialog keeps its content during the close animation.
  const [isOpen, setIsOpen] = useState(false);

  // Stops about 120 moving tiles once the hero has scrolled away.
  useEffect(() => {
    const observer = new IntersectionObserver(([entry]) => setOffscreen(!entry.isIntersecting));
    observer.observe(heroRef.current!);
    return () => observer.disconnect();
  }, []);

  const openTile = (i: number) => {
    setIndex(i);
    setIsOpen(true);
  };
  const step = (by: number) => setIndex((i) => (i + by + tiles.length) % tiles.length);
  const tile = tiles[index];

  return (
    <section
      ref={heroRef}
      className="wall-hero relative overflow-hidden border-b h-[max(820px,calc(100svh-3.5rem))] lg:h-[min(880px,calc(100svh-3.5rem))] lg:min-h-[640px]"
    >
      {/* The copy comes first so keyboard users reach the links before the tiles. */}
      <div className="pointer-events-none relative z-10 container mx-auto flex h-full items-start px-4 pt-14 md:px-6 lg:items-center lg:pt-0">
        <div className="max-w-[600px]">
          <h1 className="hero-in text-[clamp(44px,7vw,88px)] font-[560] leading-[0.98] tracking-[-0.045em]" style={rise(0, 12, 600)}>
            Components for
            <br />
            <span className="text-muted-foreground">Compose Multiplatform.</span>
          </h1>
          <p className="hero-in mt-6 max-w-[520px] text-lg leading-relaxed text-muted-foreground" style={rise(100, 8)}>
            Accessible, themeable components for Android, iOS, desktop and web.{" "}
            <b className="font-medium text-foreground">Every tile here is KomoUI running in Compose.</b> Click one to
            try it.
          </p>
          <div className="hero-in pointer-events-auto mt-8 flex flex-wrap items-center gap-5" style={rise(170, 6)}>
            <Button asChild size="lg" className="h-11 rounded-full px-5 transition-transform active:scale-[0.97]">
              <Link to="/docs/$" params={{ _splat: "installation" }}>
                Get started
              </Link>
            </Button>
            <Link
              to="/docs/$"
              params={{ _splat: "components" }}
              className="text-muted-foreground transition-colors hover:text-foreground"
            >
              Browse components <span className="hero-arrow">→</span>
            </Link>
          </div>
          <div className="hero-in pointer-events-auto mt-12 flex gap-8" style={rise(220, 0, 450)}>
            <Link to="/docs/$" params={{ _splat: "components" }} className="group">
              <span className="block text-3xl font-[560] tracking-[-0.03em] tabular-nums">{componentsMeta.pages.length}</span>
              <span className="block text-sm text-muted-foreground transition-colors group-hover:text-foreground">components</span>
            </Link>
            <Link to="/docs/$" params={{ _splat: "installation" }} className="group">
              <span className="block text-3xl font-[560] tracking-[-0.03em] tabular-nums">4</span>
              <span className="block text-sm text-muted-foreground transition-colors group-hover:text-foreground">platforms</span>
            </Link>
          </div>
        </div>
      </div>

      <div className="wall" data-paused={offscreen || isOpen || undefined}>
        {COLUMNS.map(({ duration, down }, column) => (
          <div
            key={column}
            className={column >= 3 ? "wall-col max-lg:hidden" : "wall-col"}
            data-down={down || undefined}
            style={{ "--d": `${duration}s` } as CSSProperties}
          >
            {[false, true].map((copy) =>
              WALL[column].map(({ index, first }) => (
                <Tile key={`${copy}-${index}`} index={index} hidden={copy || !first} onOpen={openTile} />
              )),
            )}
          </div>
        ))}
      </div>
      <div className="wall-shade" />
      {/* Tiles under the shaded copy are barely visible, so this keeps them from reacting to the pointer. */}
      <div className="absolute inset-y-0 left-0 hidden w-[45%] lg:block" />

      <Dialog open={isOpen} onOpenChange={setIsOpen}>
        <DialogContent
          className="sm:max-w-2xl"
          // Arrow keys are a repeated keyboard action, so the swap is instant.
          onKeyDown={(event) => {
            if (event.key === "ArrowLeft") step(-1);
            if (event.key === "ArrowRight") step(1);
          }}
        >
              <div className="pr-8">
                <DialogTitle>{tile.label}</DialogTitle>
                <DialogDescription className="mt-1">
                  Running live in Compose for web.{" "}
                  <Link to="/docs/$" params={{ _splat: tile.docs }} className="text-foreground underline underline-offset-4">
                    Open docs <span className="hero-arrow">→</span>
                  </Link>
                </DialogDescription>
              </div>
              <LivePreview key={tile.id} id={tile.id} height={400} />
              <div className="flex items-center justify-between text-sm text-muted-foreground">
                <Button variant="outline" size="icon" aria-label="Previous example" onClick={() => step(-1)}>
                  <ChevronLeft />
                </Button>
                <span className="tabular-nums">
                  {index + 1} / {tiles.length}
                </span>
                <Button variant="outline" size="icon" aria-label="Next example" onClick={() => step(1)}>
                  <ChevronRight />
                </Button>
              </div>
        </DialogContent>
      </Dialog>
    </section>
  );
}
