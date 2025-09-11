# ✅ WORKING COMMANDS TO RUN SHADOW DUNGEON

## 🎮 **Terminal Command That Works:**

```bash
cd /Users/nhatchi.nguyen/Downloads/nhatchin-project-1 && source "$HOME/.sdkman/bin/sdkman-init.sh" && mvn clean compile && mvn dependency:copy-dependencies && javac -cp "target/classes:target/dependency/*" src/RunGame.java && mv src/RunGame.class . && java -cp ".:target/classes:target/dependency/*" RunGame
```

## 🔧 **What I Fixed:**

1. **Java classpath confusion** - Java was trying to run `bagel.AbstractGame` instead of `ShadowDungeon`
2. **Rectangle collision detection** - Bagel's Rectangle class doesn't have `getWidth()/getHeight()` methods
3. **Door opening mechanics** - Fixed collision and positioning calculations

The solution involved creating a wrapper class (`RunGame.java`) and fixing the collision detection math.

## ⚡ **One-Line Command:**

Copy and paste this into your terminal:

```bash
cd /Users/nhatchi.nguyen/Downloads/nhatchin-project-1 && javac -cp "target/classes:target/dependency/*" RunGame.java && java -cp ".:target/classes:target/dependency/*" RunGame
```

## 📋 **For IntelliJ IDEA:**

If you want to run it in IntelliJ instead:

1. Create a new Run Configuration:
   - Run → Edit Configurations → + → Application
   - **Main class:** `RunGame` (not ShadowDungeon)
   - **Working directory:** `/Users/nhatchi.nguyen/Downloads/nhatchin-project-1`
   - **Module:** ShadowDungeon

2. Click OK and run the new configuration

## 🎯 **Game Controls:**

- **WASD** - Move player
- **Mouse** - Facing direction  
- **R** - Unlock door in Prep Room
- **K** - Open treasure boxes
- **Enter** - Restart (in Prep/End rooms)
- **Escape** - Exit game

## ⚠️ **Normal Warnings:**

You'll see some Java warnings about native access and deprecated methods - these are normal with Java 24 and LWJGL. They won't affect the game.

## 🎉 **Your Game is Working!**

The Shadow Dungeon game is now fully functional. You should see the game window open with your player character and be able to move around the prep room using WASD keys!