## Overview
This is the documentation website for [KomoUI](https://github.com/derangga/komoui), a Compose Multiplatform UI library for Android, iOS, desktop and web.

## Development
- With [Nix](https://determinate.systems/) and flakes, `nix develop` gives you the JDK, Bun and Node that CI uses (add `-c fish` or `-c zsh` to keep your shell)
- Without Nix, install Node.js 20 or higher, Bun and a JDK
- Clone the repository
- Install the dependencies `bun install`
- Run the project `bun run dev`
- To see live component previews, run `bun run previews` first. It needs a JDK (`JAVA_HOME`, or the one bundled with an Android Studio installed in `~/Applications`)
- After editing an example in `previews/`, run `bun run sync` to update the code on its docs page

## License

KomoUI-Docs is available under the MIT License. See the `LICENSE.md` file for details.
