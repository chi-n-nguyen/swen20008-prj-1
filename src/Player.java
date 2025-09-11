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
    
    public void update(Input input) {
        handleMovement(input);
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
    
    private void updateFacingDirection(Input input) {
        Point mousePos = input.getMousePosition();
        facingRight = mousePos.x > position.x;
        image = facingRight ? rightImage : leftImage;
    }
    
    @Override
    public void render() {
        image.draw(position.x, position.y);
    }
    
    public void takeDamage(double damage) {
        health -= damage;
        // Allow negative health to be displayed as per specifications
    }
    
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