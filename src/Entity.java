import bagel.*;
import bagel.util.Point;
import bagel.util.Rectangle;

public abstract class Entity {
    protected Point position;
    public Image image;
    protected Rectangle boundingBox;
    
    public Entity(double x, double y, String imagePath) {
        this.position = new Point(x, y);
        this.image = new Image(imagePath);
        updateBoundingBox();
    }
    
    protected void updateBoundingBox() {
        this.boundingBox = new Rectangle(position, image.getWidth(), image.getHeight());
    }
    
    public void render() {
        image.draw(position.x, position.y);
    }
    
    public Rectangle getBoundingBox() {
        return boundingBox;
    }
    
    public Point getPosition() {
        return position;
    }
    
    public void setPosition(double x, double y) {
        this.position = new Point(x, y);
        updateBoundingBox();
    }
    
    public boolean collidesWith(Entity other) {
        return this.boundingBox.intersects(other.getBoundingBox());
    }
}