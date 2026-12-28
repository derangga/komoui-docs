{
  description = "komoui-docs toolchain, shared by local development and CI";

  inputs.nixpkgs.url = "github:NixOS/nixpkgs/nixpkgs-unstable";

  outputs = { nixpkgs, ... }:
    let
      eachSystem = f: nixpkgs.lib.genAttrs [ "aarch64-darwin" "x86_64-linux" ]
        (system: f nixpkgs.legacyPackages.${system});
    in
    {
      devShells = eachSystem (pkgs: {
        default = pkgs.mkShellNoCC {
          packages = [ pkgs.bun pkgs.nodejs_22 pkgs.jdk21_headless ];
          JAVA_HOME = pkgs.jdk21_headless.home;
        };
      });
    };
}
