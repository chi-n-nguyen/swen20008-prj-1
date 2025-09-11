#!/bin/bash
cd /Users/nhatchi.nguyen/Downloads/nhatchin-project-1

echo "Running Shadow Dungeon with correct classpath..."

# Ensure we're using the right Java
source "$HOME/.sdkman/bin/sdkman-init.sh" 2>/dev/null

# Make sure it's compiled
mvn compile -q

# Run with explicit main class
java -cp "target/classes:$(echo target/dependency/*.jar | tr ' ' ':')" ShadowDungeon

echo "Game finished."