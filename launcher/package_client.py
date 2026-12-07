#!/usr/bin/env python3
"""Build the Windows game payload without copying local player data."""

from __future__ import annotations

import shutil
import sys
import zipfile
from pathlib import Path


REPO = Path(__file__).resolve().parents[1]
COMPILED = REPO / "out" / "production" / "vigoria-client"
SOURCE_ASSETS = REPO / "src" / "assets" / "minecraft"
LIBRARIES = REPO / "libs" / "libraries"
GAME_ASSETS = REPO / "libs" / "assets"
NATIVES = REPO / "1.7.10-natives"
OUTPUT = REPO / "launcher" / "release" / "vigoria-client-win.zip"
PACKAGES = ("fr", "minecraft", "net", "shadersmod")


def copy_class_packages(destination: Path) -> int:
    copied = 0
    for package in PACKAGES:
        source = COMPILED / package
        if not source.is_dir():
            raise FileNotFoundError(f"Dossier compilé absent : {source}")
        for item in source.rglob("*.class"):
            target = destination / package / item.relative_to(source)
            target.parent.mkdir(parents=True, exist_ok=True)
            shutil.copy2(item, target)
            copied += 1
    if not (destination / "minecraft" / "Start.class").is_file():
        raise FileNotFoundError("minecraft/Start.class est absent de la compilation")
    return copied


def copy_tree(source: Path, destination: Path) -> int:
    if not source.is_dir():
        raise FileNotFoundError(f"Dossier requis absent : {source}")
    shutil.copytree(source, destination, dirs_exist_ok=True)
    return sum(1 for path in destination.rglob("*") if path.is_file())


def build() -> None:
    if OUTPUT.exists():
        OUTPUT.unlink()
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    staging = OUTPUT.parent / "staging"
    if staging.exists():
        shutil.rmtree(staging)
    for name in ("client", "libraries", "assets", "natives"):
        (staging / name).mkdir(parents=True, exist_ok=True)

    classes = copy_class_packages(staging / "client")
    copy_tree(SOURCE_ASSETS, staging / "client" / "assets" / "minecraft")
    copy_tree(GAME_ASSETS / "indexes", staging / "assets" / "indexes")
    copy_tree(GAME_ASSETS / "objects", staging / "assets" / "objects")

    library_files = list(LIBRARIES.glob("*.jar"))
    if not library_files:
        raise FileNotFoundError("Aucune bibliothèque Minecraft .jar trouvée")
    for item in library_files:
        shutil.copy2(item, staging / "libraries" / item.name)

    native_files = list(NATIVES.glob("*.dll"))
    if not native_files:
        raise FileNotFoundError("Les DLL Windows de lwjgl sont absentes")
    for item in native_files:
        shutil.copy2(item, staging / "natives" / item.name)

    entries = [path for path in staging.rglob("*") if path.is_file()]
    with zipfile.ZipFile(OUTPUT, "w", compression=zipfile.ZIP_DEFLATED, compresslevel=6, allowZip64=True) as archive:
        for path in entries:
            archive.write(path, path.relative_to(staging).as_posix())

    shutil.rmtree(staging)
    size_mb = OUTPUT.stat().st_size / 1024 / 1024
    print(f"Paquet : {OUTPUT}")
    print(f"Classes Java : {classes}")
    print(f"Fichiers inclus : {len(entries)}")
    print(f"Taille compressee : {size_mb:.1f} MiB")
    print("Exclus : sauvegardes, profils, options, captures, skins, journaux et caches locaux.")


if __name__ == "__main__":
    try:
        build()
    except Exception as error:
        print(f"Erreur: {error}", file=sys.stderr)
        raise SystemExit(1)
