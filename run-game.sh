#!/bin/bash

# Shadow Dungeon Game Runner Script
# Make sure you're in the project root directory

echo "Building Shadow Dungeon..."
source "$HOME/.sdkman/bin/sdkman-init.sh"

# Clean and compile the project
mvn clean compile

# Copy dependencies
mvn dependency:copy-dependencies

echo "Starting Shadow Dungeon..."
echo "Make sure you have a display/graphics environment available!"

# Run the game with proper classpath
java -cp "target/classes:target/dependency/*" ShadowDungeon

echo "Game finished."