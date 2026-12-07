import { createFileRoute } from "@tanstack/react-router";
import { HomeLayout } from "fumadocs-ui/layouts/home";
import { baseOptions } from "@/lib/layout.shared";
import { Wall } from "@/components/home/wall";
import { Examples } from "@/components/home/examples";
import { Explore } from "@/components/home/explore";
import { homeMeta } from "@/lib/seo";

export const Route = createFileRoute("/")({
  head: () => homeMeta(),
  component: HomePage,
});

function HomePage() {
  return (
    <HomeLayout {...baseOptions()}>
      <main>
        {/* Outside the container: the wall is full-bleed, and the container would clip it. */}
        <Wall />
        <div className="container mx-auto overflow-hidden">
          <Examples />
          <Explore />
        </div>
      </main>
    </HomeLayout>
  );
}
