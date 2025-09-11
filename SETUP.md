
## 🎮 How to Run the Game

The project is now fully debugged and ready to run! Here's how to get it working in IntelliJ IDEA:

### Option 1: IntelliJ IDEA (Recommended)

#### Step 1: Open Project in IntelliJ
1. Open IntelliJ IDEA
2. Click "Open" and navigate to `/Users/nhatchi.nguyen/Downloads/nhatchin-project-1`
3. Select the folder and click "OK"
4. IntelliJ should detect it as a Maven project

#### Step 2: Configure Project
1. Wait for IntelliJ to import the Maven dependencies (this may take a few minutes)
2. If prompted about Java SDK, select Java 17 or later
3. Right-click on `pom.xml` → "Maven" → "Reload Project"

#### Step 3: Run the Game
1. Navigate to `src/ShadowDungeon.java`
2. Right-click [ShadowDungeon.java](src/ShadowDungeon.java)on the file and select "Run 'ShadowDungeon.main()'"
3. OR click the green play button next to the `main` method

#### Step 4: If You Get Errors in IntelliJ
If you see red underlines on imports:
1. File → Project Structure → Modules
2. Select your module and ensure the Source Folders include `src`
3. Go to Dependencies tab and make sure Maven dependencies are loaded
4. Try: File → "Invalidate Caches and Restart"

### Option 2: Command Line

If you prefer command line or IntelliJ isn't working:

1. Open Terminal
2. Navigate to the project directory:
   ```bash
   cd /Users/nhatchi.nguyen/Downloads/nhatchin-project-1
   ```
3. Run the provided script:
   ```bash
   ./run-game.sh
   ```

## 🔧 What Was Fixed

The following issues were identified and resolved:

### ✅ Java Version Conflicts
- **Problem**: pom.xml had conflicting compiler versions (11, 16, 17)
- **Solution**: Standardized on Java 17 throughout

### ✅ Missing Dependencies
- **Problem**: Maven wasn't installed, dependencies couldn't be resolved
- **Solution**: Installed Maven via SDKMAN, dependencies now properly loaded

### ✅ Compilation Errors
- **Problem**: Missing `Properties` import in Room classes
- **Solution**: Added `import java.util.Properties;` to PrepRoom.java and BattleRoom.java

- **Problem**: Rectangle method calls incompatible with Bagel framework
- **Solution**: Changed collision detection to use `player.image.getWidth()/getHeight()`

### ✅ Door Coordinate Parsing
- **Problem**: Properties file contains 3-value coordinates (x,y,destination) but code expected 2
- **Solution**: Updated door parsing to extract only x,y coordinates

### ✅ Health System
- **Problem**: Health was clamped to 0, preventing negative display
- **Solution**: Removed health clamping to allow negative values as per specifications

## 🎲 Game Controls

Once running, use these controls:

| Key | Action |
|-----|--------|
| **W, A, S, D** | Move player |
| **Mouse** | Determines facing direction |
| **R** | Unlock door in Prep Room |
| **K** | Open treasure boxes |
| **Enter** | Restart game (in Prep Room or End Room) |
| **Escape** | Exit game |

## 🔍 Troubleshooting

### "Red errors" in IntelliJ files:
1. **Maven not synced**: File → "Reload Maven Projects"
2. **Wrong SDK**: File → Project Structure → Project → Set Project SDK to Java 17+
3. **Cache issues**: File → "Invalidate Caches and Restart"
4. **Dependencies not loaded**: Check if `target/dependency/` folder exists and contains jar files

### Game won't start:
1. **Graphics context**: Make sure you're running on a machine with display support
2. **Resource files**: Ensure `res/` folder is in project root with all image/font files
3. **Main class**: Verify you're running `ShadowDungeon.main()`, not another class

### Performance issues:
1. **Java version**: Ensure you're using Java 17-21 (avoid Java 24 for stability)
2. **Memory**: Add VM options: `-Xmx1G -Xms512M`

## 📁 Project Structure

```
nhatchin-project-1/
├── pom.xml                 # Maven configuration (fixed)
├── src/                    # Source code (all files compiled successfully)
│   ├── ShadowDungeon.java  # Main game class ← Run this
│   ├── Player.java         # Player movement and stats
│   ├── Room.java           # Base room class
│   ├── PrepRoom.java       # Starting room
│   ├── BattleRoom.java     # Combat rooms
│   ├── EndRoom.java        # Victory/defeat screen
│   └── ...                 # Other entity classes
├── res/                    # Game resources
│   ├── *.png              # All sprite images
│   ├── *.otf              # Font file
│   └── *.properties       # Game configuration
├── target/                 # Compiled classes and dependencies
├── run-game.sh            # Executable script to run game
├── README.md              # Project documentation
└── SETUP.md               # This file

```

## ✨ Next Steps

1. **Run the game** using IntelliJ (recommended) or the shell script
2. **Test all features**:
   - Player movement in all rooms
   - Door unlocking mechanisms
   - Treasure collection
   - Enemy interactions
   - Restart functionality

3. **Development**: The codebase is ready for any additional features or modifications you need

## 🆘 Still Having Issues?

If you're still seeing problems:

1. **Check Java version**: `java --version` (should be 17+)
2. **Verify Maven**: `mvn --version` (should work after SDKMAN install)  
3. **Clean rebuild**: Delete `target/` folder, then re-import Maven project in IntelliJ
4. **Resource paths**: Ensure `res/` folder is at project root, not inside `src/`

The game is fully implemented and debugged - all red errors should be resolved once the project loads properly in IntelliJ!