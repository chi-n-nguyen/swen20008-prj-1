import bagel.*;
import bagel.util.Point;

public class Player extends Entity {
    private double health;
    private int coins;
    private boolean facingRight;
    private Image leftImage;
    private Image rightImage;
    
    public Player(double x, double y) {
        super(x, y, Constants.PLAYER_RIGHT_IMAGE);
        this.health = Constants.INITIAL_HEALTH;
        this.coins = Constants.INITIAL_COINS;
        this.facingRight = true;
        this.leftImage = new Image(Constants.PLAYER_LEFT_IMAGE);
        this.rightImage = new Image(Constants.PLAYER_RIGHT_IMAGE);
    }
    
    /**
     * Updates player state without collision checking (used when collision is handled elsewhere)
     * @param input Input from keyboard/mouse
     */
    public void update(Input input) {
        updateFacingDirection(input);
    }
    
    /**
     * Updates player with collision checking against walls
     * @param input Input from keyboard/mouse
     * @param walls List of walls to check collisions against
     */
    public void updateWithCollisionCheck(Input input, java.util.List<Wall> walls) {
        handleMovementWithCollisionCheck(input, walls);
        updateFacingDirection(input);
    }
    
    private void handleMovement(Input input) {
        double newX = position.x;
        double newY = position.y;
        
        if (input.isDown(Keys.W)) {
            newY -= Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.S)) {
            newY += Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.A)) {
            newX -= Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.D)) {
            newX += Constants.PLAYER_SPEED;
        }
        
        // Check boundaries with image dimensions
        double halfWidth = image.getWidth() / 2;
        double halfHeight = image.getHeight() / 2;
        
        if (newX >= halfWidth && newX <= Constants.WINDOW_WIDTH - halfWidth &&
            newY >= halfHeight && newY <= Constants.WINDOW_HEIGHT - halfHeight) {
            setPosition(newX, newY);
        }
    }
    
    private void handleMovementWithCollisionCheck(Input input, java.util.List<Wall> walls) {
        double deltaX = 0;
        double deltaY = 0;
        
        if (input.isDown(Keys.W)) {
            deltaY -= Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.S)) {
            deltaY += Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.A)) {
            deltaX -= Constants.PLAYER_SPEED;
        }
        if (input.isDown(Keys.D)) {
            deltaX += Constants.PLAYER_SPEED;
        }
        
        // Check X movement first
        if (deltaX != 0) {
            double newX = position.x + deltaX;
            double halfWidth = image.getWidth() / 2;
            
            // Check screen boundaries for X
            if (newX >= halfWidth && newX <= Constants.WINDOW_WIDTH - halfWidth) {
                // Check wall collisions for X movement
                double oldX = position.x;
                setPosition(newX, position.y);
                
                boolean collides = false;
                for (Wall wall : walls) {
                    if (collidesWith(wall)) {
                        collides = true;
                        break;
                    }
                }
                
                if (collides) {
                    // Restore X position if collision
                    setPosition(oldX, position.y);
                }
            }
        }
        
        // Check Y movement separately
        if (deltaY != 0) {
            double newY = position.y + deltaY;
            double halfHeight = image.getHeight() / 2;
            
            // Check screen boundaries for Y
            if (newY >= halfHeight && newY <= Constants.WINDOW_HEIGHT - halfHeight) {
                // Check wall collisions for Y movement  
                double oldY = position.y;
                setPosition(position.x, newY);
                
                boolean collides = false;
                for (Wall wall : walls) {
                    if (collidesWith(wall)) {
                        collides = true;
                        break;
                    }
                }
                
                if (collides) {
                    // Restore Y position if collision
                    setPosition(position.x, oldY);
                }
            }
        }
    }
    
    private void updateFacingDirection(Input input) {
        Point mousePos = input.getMousePosition();
        facingRight = mousePos.x > position.x;
        image = facingRight ? rightImage : leftImage;
    }
    
    @Override
    public void render() {
        image.draw(position.x, position.y);
    }
    
    /**
     * Reduces player health by the specified amount
     * @param damage Amount of damage to take (can result in negative health)
     */
    public void takeDamage(double damage) {
        health -= damage;
        // Allow negative health to be displayed as per specifications
    }
    
    /**
     * Adds coins to player's collection
     * @param amount Number of coins to add
     */
    public void addCoins(int amount) {
        coins += amount;
    }
    
    // Getters
    public double getHealth() { return health; }
    public int getCoins() { return coins; }
    public boolean isAlive() { return health > 0; }
    
    public void reset() {
        health = Constants.INITIAL_HEALTH;
        coins = Constants.INITIAL_COINS;
        facingRight = true;
        image = rightImage;
    }
}