import bagel.*;
import bagel.util.Point;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ShadowDungeon extends AbstractGame {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    
    // Property key constants
    private static final String PROP_WINDOW_WIDTH = "window.width";
    private static final String PROP_WINDOW_HEIGHT = "window.height";
    private static final String PROP_WINDOW_TITLE = "windowTitle";
    private static final String PROP_PLAYER_START = "player.start";
    private static final String PROP_PLAYER_STATS_FONT_SIZE = "playerStats.fontSize";
    private static final String PROP_HEALTH_STAT = "healthStat";
    private static final String PROP_COIN_STAT = "coinStat";
    private static final String PROP_HEALTH_DISPLAY = "healthDisplay";
    private static final String PROP_COIN_DISPLAY = "coinDisplay";
    
    private Player player;
    private Map<GameState, Room> rooms;
    private Room currentRoom;
    private GameState currentState;
    private Font healthFont;
    private Font coinFont;
    
    // Cooldown duration to prevent immediate door re-collision after room transitions
    // (0.5 seconds at 60fps)
    private static final int TRANSITION_COOLDOWN_FRAMES = 30;
    
    // Prevent immediate door re-collision after transition
    private int transitionCooldown = 0;
    
    
    public ShadowDungeon(Properties gameProps, Properties messageProps) {
        super(Integer.parseInt(gameProps.getProperty(PROP_WINDOW_WIDTH)),
              Integer.parseInt(gameProps.getProperty(PROP_WINDOW_HEIGHT)),
              messageProps.getProperty(PROP_WINDOW_TITLE));

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;
        
        initializeGame();
    }
    
    private void initializeGame() {
        // Initialize player
        Point playerStart = IOUtils.parseCoords(GAME_PROPS.getProperty(PROP_PLAYER_START));
        player = new Player(playerStart.x, playerStart.y);
        
        // Initialize rooms - these persist throughout the game to maintain state
        rooms = new HashMap<>();
        rooms.put(GameState.PREP_ROOM, new PrepRoom(GAME_PROPS, MESSAGE_PROPS));
        rooms.put(GameState.BATTLE_ROOM_A, new BattleRoom(GameState.BATTLE_ROOM_A, GAME_PROPS, MESSAGE_PROPS));
        rooms.put(GameState.BATTLE_ROOM_B, new BattleRoom(GameState.BATTLE_ROOM_B, GAME_PROPS, MESSAGE_PROPS));
        // EndRoom will be created when needed with correct win/lose state
        
        // Set initial state
        currentState = GameState.PREP_ROOM;
        currentRoom = rooms.get(currentState);
        
        // Initialize fonts
        int fontSize = Integer.parseInt(GAME_PROPS.getProperty(PROP_PLAYER_STATS_FONT_SIZE));
        healthFont = new Font(Constants.FONT_PATH, fontSize);
        coinFont = new Font(Constants.FONT_PATH, fontSize);
    }
    
    /**
     * Main game update loop - handles input, game logic, and rendering
     * @param input Input from keyboard/mouse
     */
    @Override
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
            return;
        }
        
        boolean gameRestarted = false;
        
        // Handle restart - only in Prep Room or End Room when standing on restart area
        if (input.wasPressed(Keys.ENTER)) {
            if ((currentState == GameState.PREP_ROOM || currentState == GameState.END_ROOM) &&
                currentRoom.getRestartArea() != null && player.collidesWith(currentRoom.getRestartArea())) {
                restartGame();
                gameRestarted = true;
            }
        }
        
        // Only update game logic if not restarted (avoid updating stale state)
        if (!gameRestarted) {
            // Decrement transition cooldown to prevent immediate re-collision
            if (transitionCooldown > 0) {
                transitionCooldown--;
            }
            
            // Update player with collision checking against walls
            player.updateWithCollisionCheck(input, currentRoom.getWalls());
            
            // Update current room for input handling (needed for restart in EndRoom)
            currentRoom.update(input, player);
            
            // Check if player died AFTER room update (to account for river damage)
            if (!player.isAlive() && currentState != GameState.END_ROOM) {
                transitionToEndRoom(false);
            }
            
            // Only check room transitions if player is alive and cooldown expired
            if (player.isAlive() && transitionCooldown == 0) {
                GameState nextRoom = currentRoom.checkDoorTransitions(player);
                if (nextRoom != null) {
                    if (nextRoom == GameState.END_ROOM) {
                        // Player won by reaching End Room through doors
                        transitionToEndRoom(true);
                    } else {
                        transitionToRoom(nextRoom);
                    }
                }
            }
        }
        
        // Always render the current state
        render();
    }
    
    private void render() {
        // Render current room
        currentRoom.render();
        
        // Render player
        player.render();
        
        // Render UI
        renderUI();
    }
    
    private void renderUI() {
        // Health display - shows negative values including -0.0
        Point healthPos = IOUtils.parseCoords(GAME_PROPS.getProperty(PROP_HEALTH_STAT));
        String healthText = MESSAGE_PROPS.getProperty(PROP_HEALTH_DISPLAY) + " " + 
                           String.format("%.1f", player.getHealth());
        healthFont.drawString(healthText, healthPos.x, healthPos.y);
        
        // Coin display
        Point coinPos = IOUtils.parseCoords(GAME_PROPS.getProperty(PROP_COIN_STAT));
        String coinText = MESSAGE_PROPS.getProperty(PROP_COIN_DISPLAY) + " " + player.getCoins();
        coinFont.drawString(coinText, coinPos.x, coinPos.y);
    }
    
    /**
     * Transitions player to a new room and positions them at the correct door
     * @param newState The room to transition to
     */
    private void transitionToRoom(GameState newState) {
        GameState previousState = currentState;
        currentState = newState;
        
        // Handle EndRoom specially - it should always be created fresh
        if (newState == GameState.END_ROOM) {
            // This should not happen as EndRoom transitions go through transitionToEndRoom
            // But just in case, create with neutral state
            rooms.put(GameState.END_ROOM, new EndRoom(GAME_PROPS, MESSAGE_PROPS, false));
        }
        
        currentRoom = rooms.get(currentState);
        
        // Position player at the door that connects to where they came FROM
        positionPlayerAtCorrectDoor(previousState);
        
        // Set cooldown to prevent immediate re-collision
        transitionCooldown = TRANSITION_COOLDOWN_FRAMES;
    }
    
    private void positionPlayerAtCorrectDoor(GameState previousState) {
        // According to spec: "aligning the centre of player's sprite to the centre of the corresponding primary door"
        // Find the door in the new room that connects back to the previous room
        for (Door door : currentRoom.getDoors()) {
            if (door.getDestination() == previousState) {
                Point doorCenter = door.getPosition();
                player.setPosition(doorCenter.x, doorCenter.y);
                return;
            }
        }
        
        // Fallback: if no matching door found, use the first door (this should be the primary door)
        if (!currentRoom.getDoors().isEmpty()) {
            Point doorCenter = currentRoom.getDoors().get(0).getPosition();
            player.setPosition(doorCenter.x, doorCenter.y);
        }
    }
    
    /**
     * Transitions player to EndRoom with appropriate win/lose state
     * @param won true if player won (reached EndRoom through doors), false if lost (health <= 0)
     */
    private void transitionToEndRoom(boolean won) {
        // Create a fresh EndRoom with the correct win state
        EndRoom endRoom = new EndRoom(GAME_PROPS, MESSAGE_PROPS, won);
        rooms.put(GameState.END_ROOM, endRoom);
        
        if (!won) {
            // Player lost - teleport to starting position as per spec
            Point startPos = IOUtils.parseCoords(GAME_PROPS.getProperty(PROP_PLAYER_START));
            player.setPosition(startPos.x, startPos.y);
        } else {
            // Player won - position at door like normal transition
            if (!endRoom.getDoors().isEmpty()) {
                Point doorCenter = endRoom.getDoors().get(0).getPosition();
                player.setPosition(doorCenter.x, doorCenter.y);
            }
        }
        
        currentState = GameState.END_ROOM;
        currentRoom = endRoom;
        
        // Set cooldown for EndRoom transitions too
        transitionCooldown = TRANSITION_COOLDOWN_FRAMES;
    }
    
    /**
     * Restarts the game by resetting player and all rooms to initial state
     */
    private void restartGame() {
        // Reset player to starting position and health/coins
        Point startPos = IOUtils.parseCoords(GAME_PROPS.getProperty(PROP_PLAYER_START));
        player.setPosition(startPos.x, startPos.y);
        player.reset();
        
        // Reinitialize rooms to reset all states
        rooms.clear();
        rooms.put(GameState.PREP_ROOM, new PrepRoom(GAME_PROPS, MESSAGE_PROPS));
        rooms.put(GameState.BATTLE_ROOM_A, new BattleRoom(GameState.BATTLE_ROOM_A, GAME_PROPS, MESSAGE_PROPS));
        rooms.put(GameState.BATTLE_ROOM_B, new BattleRoom(GameState.BATTLE_ROOM_B, GAME_PROPS, MESSAGE_PROPS));
        // EndRoom will be created when needed with correct win/lose state
        
        // Reset to prep room
        currentState = GameState.PREP_ROOM;
        currentRoom = rooms.get(currentState);
    }
    

    /**
     * The main entry point of the Shadow Dungeon game.
     * This method loads the game properties and message files, initializes the game,
     * and starts the game loop.
     *
     * @param args Command-line arguments (not used in this game).
     */
    public static void main(String[] args) {
        try {
            System.out.println("Starting Shadow Dungeon...");
            Properties gameProps = IOUtils.readPropertiesFile("res/app.properties");
            Properties messageProps = IOUtils.readPropertiesFile("res/message.properties");
            ShadowDungeon game = new ShadowDungeon(gameProps, messageProps);
            game.run();
        } catch (Exception e) {
            System.err.println("Error starting game: " + e.getMessage());
            System.err.println("Failed to initialize Shadow Dungeon. Please check your resource files.");
        }
    }
}
