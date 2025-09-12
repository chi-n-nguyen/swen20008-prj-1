import bagel.Font;
import bagel.util.Point;
import java.util.Properties;

public class EndRoom extends Room {
    private boolean playerWon;
    
    public EndRoom(Properties gameProps, Properties messageProps, boolean playerWon) {
        super(GameState.END_ROOM, gameProps, messageProps);
        this.playerWon = playerWon;
        
        // Initialize door with correct state after constructor
        initializeDoor();
    }
    
    @Override
    protected void initializeRoom() {
        // Add restart area
        Point restartPos = IOUtils.parseCoords(gameProps.getProperty("restartarea.end"));
        restartArea = new RestartArea(restartPos.x, restartPos.y);
    }
    
    /**
     * Initializes the door with appropriate locked/unlocked state based on win/lose condition
     * Called after constructor to ensure playerWon is properly set
     */
    private void initializeDoor() {
        // Add door back to Battle Room B - parse only x,y coordinates
        String[] doorData = gameProps.getProperty("door.end").split(",");
        Point doorPos = new Point(Double.parseDouble(doorData[0]), Double.parseDouble(doorData[1]));
        Door door = new Door(doorPos.x, doorPos.y, GameState.BATTLE_ROOM_B);
        
        if (playerWon) {
            door.unlock(); // Unlock door if player won - allows return to cleared rooms
        } else {
            door.lock(); // Lock door if player lost - prevents leaving
        }
        doors.add(door);
    }
    
    @Override
    public void render() {
        super.render();
        
        // Render end message
        Font font = new Font(Constants.FONT_PATH,
                           Integer.parseInt(gameProps.getProperty("title.fontSize")));
        
        String message = playerWon ? messageProps.getProperty("gameEnd.won") : 
                                   messageProps.getProperty("gameEnd.lost");
        
        font.drawString(message,
                       Constants.WINDOW_WIDTH/2.0 - font.getWidth(message)/2.0,
                       Integer.parseInt(gameProps.getProperty("title.y")));
    }
    
    public void setPlayerWon(boolean won) {
        this.playerWon = won;
        if (won && !doors.isEmpty()) {
            doors.get(0).unlock();
        } else if (!doors.isEmpty()) {
            doors.get(0).lock();
        }
    }
}