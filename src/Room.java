import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public abstract class Room {
    protected GameState roomType;
    protected List<Door> doors;
    protected List<Wall> walls;
    protected List<River> rivers;
    protected List<TreasureBox> treasureBoxes;
    protected List<KeyBulletKin> enemies;
    protected RestartArea restartArea;
    protected Properties gameProps;
    protected Properties messageProps;
    
    public Room(GameState roomType, Properties gameProps, Properties messageProps) {
        this.roomType = roomType;
        this.gameProps = gameProps;
        this.messageProps = messageProps;
        this.doors = new ArrayList<>();
        this.walls = new ArrayList<>();
        this.rivers = new ArrayList<>();
        this.treasureBoxes = new ArrayList<>();
        this.enemies = new ArrayList<>();
        initializeRoom();
    }
    
    protected abstract void initializeRoom();
    
    public void render() {
        // Render background
        Image background = new Image(Constants.BACKGROUND_IMAGE);
        background.draw(Constants.WINDOW_WIDTH/2.0, Constants.WINDOW_HEIGHT/2.0);
        
        // Render all entities
        for (Wall wall : walls) wall.render();
        for (River river : rivers) river.render();
        for (TreasureBox box : treasureBoxes) box.render();
        for (KeyBulletKin enemy : enemies) enemy.render();
        for (Door door : doors) door.render();
        if (restartArea != null) restartArea.render();
    }
    
    public void update(Input input, Player player) {
        handlePlayerCollisions(player);
        handlePlayerInteractions(input, player);
    }
    
    protected void handlePlayerCollisions(Player player) {
        // Wall collisions are now handled during movement - no need to check here
        
        // Check river damage
        for (River river : rivers) {
            if (player.collidesWith(river)) {
                player.takeDamage(Constants.RIVER_DAMAGE_PER_FRAME);
            }
        }
        
        // Enemy interactions are handled by subclasses (e.g., BattleRoom)
    }
    
    protected void handlePlayerInteractions(Input input, Player player) {
        // Treasure box interaction
        if (input.wasPressed(Keys.K)) {
            for (int i = treasureBoxes.size() - 1; i >= 0; i--) {
                TreasureBox box = treasureBoxes.get(i);
                if (player.collidesWith(box)) {
                    player.addCoins(box.getCoinValue());
                    treasureBoxes.remove(i);
                    break;
                }
            }
        }
        
        // Restart area interaction (handled in main game class)
    }
    
    // Wall collision is now handled during player movement - method removed
    
    protected void unlockAllDoors() {
        for (Door door : doors) {
            door.unlock();
        }
    }
    
    public GameState checkDoorTransitions(Player player) {
        for (Door door : doors) {
            if (!door.isLocked() && player.collidesWith(door)) {
                return door.getDestination();
            }
        }
        return null;
    }
    
    // Getters
    public List<Door> getDoors() { return doors; }
    public List<Wall> getWalls() { return walls; }
    public GameState getRoomType() { return roomType; }
    public RestartArea getRestartArea() { return restartArea; }
}