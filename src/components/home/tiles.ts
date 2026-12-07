// The homepage wall. `bun run tiles` screenshots each id into public/home/tiles/; re-run it after changing one.
export interface Tile {
  /** Example id under previews/src/commonMain/kotlin/examples. */
  id: string;
  label: string;
  /** Docs page under /docs/ that the dialog links to. */
  docs: string;
}

export const tiles: Tile[] = [
  { id: "showcase/payout", label: "Payout threshold", docs: "components/slider" },
  { id: "chart/bar-grouped", label: "Grouped bar chart", docs: "components/chart" },
  { id: "showcase/notifications", label: "Notification settings", docs: "components/switch" },
  { id: "calendar/range-calendar", label: "Range calendar", docs: "components/calendar" },
  { id: "showcase/team", label: "Team members", docs: "components/avatar" },
  { id: "data-table/with-selection", label: "Data table with selection", docs: "components/data-table" },
  { id: "showcase/revenue", label: "Revenue chart", docs: "components/chart" },
  { id: "field/with-error", label: "Field with error", docs: "components/field" },
  { id: "showcase/account", label: "Account access", docs: "components/input" },
  { id: "chart/line-multi", label: "Line chart", docs: "components/chart" },
  { id: "showcase/plan", label: "Choose a plan", docs: "components/radio-group" },
  { id: "tabs/default", label: "Tabs", docs: "components/tabs" },
  { id: "showcase/upload", label: "File upload progress", docs: "components/progress" },
  { id: "empty/with-actions", label: "Empty state", docs: "components/empty" },
  { id: "showcase/verify", label: "Verify email", docs: "components/input-otp" },
  { id: "chart/area-multi", label: "Area chart", docs: "components/chart" },
  { id: "showcase/danger-zone", label: "Danger zone", docs: "components/alert" },
  { id: "showcase/orders", label: "Recent orders", docs: "components/tabs" },
  { id: "data-table/sortable", label: "Sortable data table", docs: "components/data-table" },
  { id: "chart/bar-labeled", label: "Labeled bar chart", docs: "components/chart" },
  { id: "accordion/default", label: "Accordion", docs: "components/accordion" },
  { id: "alert/with-icon", label: "Alert", docs: "components/alert" },
];

export const tileImage = (id: string, theme: "light" | "dark") =>
  `/home/tiles/${id.replace("/", "--")}-${theme}.webp`;
