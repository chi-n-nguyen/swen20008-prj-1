# Shadow Dungeon - Project 1

A 2D dungeon adventure game built with Java using the Bagel framework and LWJGL.

## Game Overview

Shadow Dungeon is a multi-room exploration game where the player navigates through different rooms, collects treasures, battles enemies, and unlocks doors to progress through the dungeon.

### Game Features

- **4 Distinct Rooms**: Prep Room, Battle Room A, Battle Room B, and End Room
- **Player Movement**: WASD controls with mouse-based facing direction
- **Interactive Elements**: Doors, treasure boxes, enemies, walls, and rivers
- **Combat System**: Touch-based enemy elimination
- **Health & Coins**: Real-time display of player stats
- **Restart Functionality**: Return to beginning from specific areas

## Controls

| Key | Action |
|-----|--------|
| W, A, S, D | Move player |
| Mouse | Determines facing direction |
| R | Unlock door in Prep Room |
| K | Open treasure boxes |
| Enter | Restart game (in Prep Room or End Room) |
| Escape | Exit game |

## Gameplay Mechanics

### Room Progression
1. **Prep Room**: Starting area with tutorial message and unlockable door
2. **Battle Room A**: First combat area with walls and enemies
3. **Battle Room B**: Second combat area with rivers and treasure
4. **End Room**: Victory/defeat screen with restart option

### Door System
- Doors start locked and must be unlocked to proceed
- Prep Room door unlocks with R key
- Battle Room doors lock when player moves away, unlock when enemies defeated
- End Room door availability depends on victory/defeat status

### Combat
- Touch enemies to defeat them
- Defeating all enemies in a room unlocks doors
- No traditional health-based combat

### Environmental Hazards
- **Rivers**: Cause continuous damage (0.2 health per frame) while touching
- **Walls**: Block player movement with collision detection

### Treasure System
- Treasure boxes contain coins
- Use K key to open boxes when adjacent
- Boxes are consumed after opening

## Architecture

### Design Patterns
- **Inheritance**: Entity base class for all game objects
- **State Pattern**: GameState enum for room management
- **Observer Pattern**: Input handling and game state updates

### Key Classes

#### Core Classes
- **ShadowDungeon**: Main game loop and state management
- **GameState**: Enum defining all possible room states

#### Entity Hierarchy
- **Entity** (Abstract): Base class with position, rendering, and collision
  - **Player**: Movement, health, coins, facing direction
  - **Door**: Lock/unlock states and room transitions
  - **Wall**: Collision obstacles
  - **River**: Damage-dealing terrain
  - **TreasureBox**: Collectible items with coin rewards
  - **KeyBulletKin**: Enemy entities
  - **RestartArea**: Game reset triggers

#### Room System
- **Room** (Abstract): Base room functionality and entity management
  - **PrepRoom**: Tutorial and starting area
  - **BattleRoom**: Combat areas with enemies and obstacles
  - **EndRoom**: Victory/defeat screens

### Key Design Decisions

#### Collision System
- Uses Rectangle intersection for collision detection
- Simple collision resolution moves player to nearest non-colliding position
- Wall collision prevents movement rather than causing damage

#### Health System
- Allows negative health values to be displayed (as per specifications)
- River damage applies continuously while in contact
- Health reaches exactly 0 or below for game over state

#### Room Transitions
- Player position resets to door centers when transitioning
- Door states persist between transitions
- Room entities reinitialize on game restart

## Configuration

### Properties Files
- **app.properties**: Game settings, coordinates, and UI configuration
- **message.properties**: All display text and messages

### Asset Files
All sprites and resources located in `res/` directory:
- Player sprites (left/right facing)
- Environment tiles (walls, rivers, doors)
- UI elements and fonts

## Building and Running

### Prerequisites
- Java 17 or higher
- Maven for dependency management
- LWJGL and Bagel framework dependencies

### Build Commands
```bash
# Compile the project
mvn compile

# Run the game
mvn exec:java -Dexec.mainClass="ShadowDungeon"
```

### Dependencies
- LWJGL 3.3.1 (OpenGL, GLFW, OpenAL, STB)
- Bagel Framework 1.9.3
- Platform-specific native libraries

## Game Flow

```
Prep Room
    ↓ (R key unlocks door)
Battle Room A
    ↓ (defeat enemies)
Battle Room B  
    ↓ (defeat enemies)
End Room
    ↓ (Enter on restart area)
Back to Prep Room
```

## Implementation Highlights

### Efficient Collision Detection
- Bounding box intersection using Rectangle class
- Overlap calculation for smooth collision resolution
- Separate handling for different collision types

### Property-Driven Configuration
- All coordinates and settings loaded from properties files
- Easy modification without code changes
- Consistent coordinate parsing with IOUtils

### Robust State Management
- Clear separation between room states
- Proper entity lifecycle management
- Restart functionality preserves game integrity

## Known Limitations

- Simple rectangular collision bounds (no pixel-perfect collision)
- Basic enemy AI (stationary entities)
- No animation system for movement
- Fixed camera position (no scrolling)

## Testing Strategy

### Manual Testing Checklist
- [ ] Player movement in all directions
- [ ] Door locking/unlocking mechanics
- [ ] Wall collision detection
- [ ] River damage application
- [ ] Treasure box interactions
- [ ] Enemy collision and door unlocking
- [ ] Room transitions
- [ ] UI display accuracy
- [ ] Restart functionality
- [ ] Game over conditions

### Integration Testing
- Room transition sequences
- Property file loading
- Asset loading and rendering
- Input handling across all game states

## Future Enhancements

- Smooth movement animation
- Advanced enemy AI with pathfinding
- Sound effects and background music
- Particle effects for combat and interactions
- Save/load game functionality
- Multiple difficulty levels
- Procedurally generated rooms

---

**Author**: Nhat Chi Nguyen, 1492182 \
**Course**: SWEN20008  
**Assignment**: Project 1 - Shadow Dungeon  
**Framework**: Bagel 1.9.3 with LWJGL 3.3.1