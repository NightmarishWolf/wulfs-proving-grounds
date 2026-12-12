#!/bin/bash
# Builds Wülfs Proving Grounds. Needs JDK 17+ and curl. Output: out/wulfs-proving-grounds-<version>.jar
set -e
cd "$(dirname "$0")"
./get-game.sh
GAME=${GAME:-Mindustry.jar}
VERSION=$(grep -o 'version: "[^"]*"' mod.hjson | cut -d'"' -f2)
rm -rf build out; mkdir -p build/classes out
javac -nowarn -encoding UTF-8 --release 17 -cp "$GAME" -d build/classes $(find src -name '*.java')
cp mod.hjson build/classes/
cp -r assets/. build/classes/
(cd build/classes && jar cf ../../out/wulfs-proving-grounds-$VERSION.jar .)
echo built $VERSION
