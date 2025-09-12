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
        // Rectangle constructor takes top-left corner, but position is center
        // So we need to offset by half width/height
        double halfWidth = image.getWidth() / 2;
        double halfHeight = image.getHeight() / 2;
        Point topLeft = new Point(position.x - halfWidth, position.y - halfHeight);
        this.boundingBox = new Rectangle(topLeft, image.getWidth(), image.getHeight());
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