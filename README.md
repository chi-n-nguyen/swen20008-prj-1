# Shadow Dungeon Game

A 2D dungeon exploration game built with Java and the Bagel graphics library.

## Game Overview

Shadow Dungeon is a top-down adventure game where players navigate through interconnected rooms, battle enemies, collect treasures, and avoid hazards. The objective is to reach the End Room through a series of Battle Rooms while managing health and collecting coins.

## Game Features

- **Room System**: Four interconnected rooms (Prep Room, Battle Room A, Battle Room B, End Room)
- **Player Movement**: WASD controls with mouse-based facing direction
- **Combat**: Touch-based enemy defeat system
- **Treasure Collection**: Press K to collect coins from treasure boxes
- **Hazard System**: River tiles that continuously damage the player
- **Win/Lose Conditions**: 
  - Win: Reach End Room through doors (door unlocks, can explore previous rooms)
  - Lose: Health drops to 0 or below (door locks, must restart)

## Class Design

### Core Classes

- **`ShadowDungeon`**: Main game class extending AbstractGame, manages game loop, input handling, and room transitions
- **`Player`**: Represents the player character with health, coins, position, and movement logic
- **`Room`**: Abstract base class for all room types with common functionality
- **`GameState`**: Enum defining the four room states

### Room Classes

- **`PrepRoom`**: Starting room with tutorial messages and restart area
- **`BattleRoom`**: Combat rooms with enemies, doors, and obstacles
- **`EndRoom`**: Final room with win/lose messages and conditional door locking

### Entity Classes

- **`Entity`**: Base class for all game objects with position and collision detection
- **`Door`**: Handles room transitions with locking/unlocking functionality
- **`Wall`**: Collision obstacles that block player movement
- **`River`**: Hazard tiles that damage the player continuously
- **`TreasureBox`**: Collectible items that provide coins
- **`KeyBulletKin`**: Enemy that must be defeated to unlock doors
- **`RestartArea`**: Interactive zones for game restart

### Utility Classes

- **`Constants`**: Centralized game constants and configuration
- **`IOUtils`**: File I/O operations for loading properties and parsing coordinates
- **`GameState`**: Enum for room state management

## Design Decisions

### Door Collision Detection
- **Implementation**: Any part of player sprite overlapping door triggers transition
- **Rationale**: More forgiving than center-point detection, better user experience

### Health Display
- **Implementation**: Shows negative values including -0.0 when health drops below zero
- **Rationale**: Follows specification requirement to display negative health before game over

### River Damage
- **Implementation**: Continuous 0.2 damage per frame while any part of player touches river
- **Rationale**: Matches specification for continuous damage while in contact

### Win/Lose State Management
- **Implementation**: EndRoom door state determined by how player reached the room
- **Win**: Door unlocked, player can return to previous rooms
- **Lose**: Door locked, player must restart game

### Player Can Lose After Winning
- **Implementation**: After winning, if player returns to previous rooms and dies, they lose
- **Rationale**: Maintains game challenge even after initial victory

## Technical Implementation

### Property Management
- Uses constants for all property keys to improve maintainability
- Dynamic loading of coordinates and configuration from app.properties
- Centralized font and UI element positioning

### Collision Detection
- Rectangle-based collision detection using Bagel's built-in methods
- Separate collision checking for walls, doors, enemies, and collectibles
- Predictive movement to prevent wall-clipping

### State Management
- GameState enum for clean room transition logic
- Room persistence to maintain state across transitions
- Proper cleanup and reset functionality for game restart

## Assumptions Made

1. **Player Movement**: Player can face any direction independent of movement direction
2. **Enemy Behavior**: KeyBulletKin disappears immediately upon contact (no animation)
3. **Treasure Collection**: Requires explicit K key press, not automatic collection
4. **Room Transitions**: Immediate transitions with cooldown to prevent rapid re-triggering
5. **Health Display**: Negative health values are displayed before game over transition
6. **Door States**: Win state allows exploration, lose state forces restart

## File Structure

```
src/
├── ShadowDungeon.java      # Main game class
├── Player.java             # Player character
├── Room.java               # Abstract room base class
├── PrepRoom.java           # Starting room
├── BattleRoom.java         # Combat rooms
├── EndRoom.java            # Final room
├── Entity.java             # Base entity class
├── Door.java               # Room transition doors
├── Wall.java               # Collision obstacles
├── River.java              # Hazard tiles
├── TreasureBox.java        # Collectible items
├── KeyBulletKin.java       # Enemy
├── RestartArea.java        # Restart zones
├── Constants.java          # Game constants
├── IOUtils.java            # Utility functions
└── GameState.java          # Room state enum
```

## Controls

- **WASD**: Move player
- **Mouse**: Control player facing direction
- **K**: Collect treasure (when standing on treasure box)
- **Enter**: Restart game (when standing on restart area)
- **Escape**: Exit game

## Dependencies

- Java 17+
- Bagel Graphics Library v1.9.3
- LWJGL 3.3.1 (included in dependencies)