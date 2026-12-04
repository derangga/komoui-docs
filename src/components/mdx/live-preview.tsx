import { useEffect, useRef, useState, useSyncExternalStore } from "react";
import { cn } from "@/lib/utils";
import { Skeleton } from "@/components/ui/skeleton";

interface LivePreviewProps {
  id: string;
  height: number;
}

type Status = "Loading" | "Ready" | "Failed";

// The long form in dev because Vite serves no directory index from public/.
const PREVIEWS_PATH = import.meta.env.DEV ? "/previews/index.html" : "/previews/";
const READY_MESSAGE = "komo-preview-ready";
const TIMEOUT_MS = 30_000;
// A minimal module with one GC struct type; it validates only on WasmGC engines.
const WASM_GC_PROBE = new Uint8Array([0, 97, 115, 109, 1, 0, 0, 0, 1, 5, 1, 95, 1, 120, 0]);

function supportsWasmGC() {
  return typeof WebAssembly === "object" && WebAssembly.validate(WASM_GC_PROBE);
}

function readTheme() {
  return document.documentElement.classList.contains("dark") ? "dark" : "light";
}

function subscribeTheme(onChange: () => void) {
  const observer = new MutationObserver(onChange);
  observer.observe(document.documentElement, { attributeFilter: ["class"] });
  return () => observer.disconnect();
}

function useDocsTheme() {
  return useSyncExternalStore(subscribeTheme, readTheme, () => "light");
}

function isPreviewDocument(frame: HTMLIFrameElement) {
  return !!frame.contentDocument?.querySelector('meta[name="komo-preview"]');
}

function applyTheme(frame: HTMLIFrameElement | null) {
  // Skips about:blank, where replace() would start a second navigation; the ready message applies the theme again.
  if (!frame || !isPreviewDocument(frame)) return;
  const { location } = frame.contentWindow!;
  // Built from the frame's own URL so that only the hash changes, even if the server redirected.
  const url = new URL(location.href);
  url.hash = readTheme();
  location.replace(url);
}

function Message({ children }: { children: string }) {
  return <p className="px-6 text-center text-sm text-muted-foreground">{children}</p>;
}

// Mounted only on the client and only near the viewport, so each remount starts fresh.
function Frame({ id }: { id: string }) {
  const frameRef = useRef<HTMLIFrameElement>(null);
  const theme = useDocsTheme();
  const [src] = useState(() => `${PREVIEWS_PATH}?id=${id}#${readTheme()}`);
  const [status, setStatus] = useState<Status>("Loading");

  // A preview that became ready never turns into a failure.
  const fail = () => setStatus((s) => (s === "Ready" ? s : "Failed"));

  useEffect(() => applyTheme(frameRef.current), [theme]);

  useEffect(() => {
    const onMessage = (event: MessageEvent) => {
      const win = frameRef.current?.contentWindow;
      if (!win || event.source !== win) return;
      if (event.origin !== location.origin || event.data !== READY_MESSAGE) return;
      setStatus("Ready");
      applyTheme(frameRef.current);
    };
    window.addEventListener("message", onMessage);
    const timeout = setTimeout(fail, TIMEOUT_MS);
    return () => {
      window.removeEventListener("message", onMessage);
      clearTimeout(timeout);
    };
  }, []);

  if (status === "Failed") {
    return <Message>The live preview couldn't load. The code tab has the example.</Message>;
  }

  return (
    <>
      {status === "Loading" && <Skeleton className="absolute inset-6" />}
      <iframe
        ref={frameRef}
        src={src}
        title={`${id} live preview`}
        // opacity, not visibility, so the browser keeps rendering the first frame
        className={cn("relative size-full border-0", status === "Loading" && "opacity-0")}
        onLoad={(event) => {
          if (event.currentTarget.contentDocument?.URL === "about:blank") return;
          if (!isPreviewDocument(event.currentTarget)) fail();
        }}
      />
    </>
  );
}

export function LivePreview({ id, height }: LivePreviewProps) {
  const rootRef = useRef<HTMLDivElement>(null);
  const [isSupported, setIsSupported] = useState<boolean>();
  const [isNear, setIsNear] = useState(false);

  useEffect(() => {
    setIsSupported(supportsWasmGC());
    const el = rootRef.current;
    if (!el) return;

    const observer = new IntersectionObserver(
      (entries) => setIsNear(entries[entries.length - 1].isIntersecting),
      { rootMargin: "300px" }
    );

    observer.observe(el);
    return () => observer.disconnect();
  }, []);

  return (
    <div
      ref={rootRef}
      style={{ height }}
      className="relative flex w-full items-center justify-center overflow-hidden border rounded-md my-[6.5px]"
    >
      {isSupported === false ? (
        <Message>This browser can't run the live preview. The code tab has the example.</Message>
      ) : isSupported && isNear ? (
        <Frame key={id} id={id} />
      ) : (
        <Skeleton className="absolute inset-6" />
      )}
    </div>
  );
}
