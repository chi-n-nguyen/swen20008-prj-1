public class Constants {
    // Window settings
    public static final int WINDOW_WIDTH = 1024;
    public static final int WINDOW_HEIGHT = 768;
    
    // Player settings
    public static final double PLAYER_SPEED = 3.0;
    public static final double INITIAL_HEALTH = 100.0;
    public static final int INITIAL_COINS = 0;
    
    // River damage
    public static final double RIVER_DAMAGE_PER_FRAME = 0.2;
    
    // Image paths
    public static final String BACKGROUND_IMAGE = "res/background.png";
    public static final String PLAYER_LEFT_IMAGE = "res/player_left.png";
    public static final String PLAYER_RIGHT_IMAGE = "res/player_right.png";
    public static final String LOCKED_DOOR_IMAGE = "res/locked_door.png";
    public static final String UNLOCKED_DOOR_IMAGE = "res/unlocked_door.png";
    public static final String WALL_IMAGE = "res/wall.png";
    public static final String RIVER_IMAGE = "res/river.png";
    public static final String TREASURE_BOX_IMAGE = "res/treasure_box.png";
    public static final String KEY_BULLET_KIN_IMAGE = "res/key_bullet_kin.png";
    public static final String RESTART_AREA_IMAGE = "res/restart_area.png";
    
    // Font
    public static final String FONT_PATH = "res/wheaton.otf";
    
    // Private constructor to prevent instantiation
    private Constants() {}
}