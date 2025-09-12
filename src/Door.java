import bagel.Image;

public class Door extends Entity {
    private boolean locked;
    private final GameState destinationRoom;
    private final Image lockedImage;
    private final Image unlockedImage;
    
    public Door(double x, double y, GameState destination) {
        super(x, y, Constants.LOCKED_DOOR_IMAGE);
        this.locked = true;
        this.destinationRoom = destination;
        this.lockedImage = new Image(Constants.LOCKED_DOOR_IMAGE);
        this.unlockedImage = new Image(Constants.UNLOCKED_DOOR_IMAGE);
    }
    
    public void unlock() {
        locked = false;
        image = unlockedImage;
    }
    
    public void lock() {
        locked = true;
        image = lockedImage;
    }
    
    public boolean isLocked() { 
        return locked; 
    }
    
    public GameState getDestination() { 
        return destinationRoom; 
    }
}