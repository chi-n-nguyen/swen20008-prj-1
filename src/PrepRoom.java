import bagel.*;
import bagel.util.Point;
import java.util.Properties;

public class PrepRoom extends Room {
    public PrepRoom(Properties gameProps, Properties messageProps) {
        super(GameState.PREP_ROOM, gameProps, messageProps);
    }
    
    @Override
    protected void initializeRoom() {
        // Add door to Battle Room A - parse only x,y coordinates
        String[] doorData = gameProps.getProperty("door.prep").split(",");
        Point doorPos = new Point(Double.parseDouble(doorData[0]), Double.parseDouble(doorData[1]));
        doors.add(new Door(doorPos.x, doorPos.y, GameState.BATTLE_ROOM_A));
        
        // Add restart area
        Point restartPos = IOUtils.parseCoords(gameProps.getProperty("restartarea.prep"));
        restartArea = new RestartArea(restartPos.x, restartPos.y);
    }
    
    @Override
    public void render() {
        super.render();
        
        // Render messages
        Font font = new Font(Constants.FONT_PATH, 
                           Integer.parseInt(gameProps.getProperty("title.fontSize")));
        
        // Title
        String title = messageProps.getProperty("title");
        font.drawString(title, 
                       Constants.WINDOW_WIDTH/2.0 - font.getWidth(title)/2.0,
                       Integer.parseInt(gameProps.getProperty("title.y")));
        
        // Move message
        Font promptFont = new Font(Constants.FONT_PATH,
                                 Integer.parseInt(gameProps.getProperty("prompt.fontSize")));
        String moveMsg = messageProps.getProperty("moveMessage");
        promptFont.drawString(moveMsg,
                            Constants.WINDOW_WIDTH/2.0 - promptFont.getWidth(moveMsg)/2.0,
                            Integer.parseInt(gameProps.getProperty("moveMessage.y")));
    }
    
    @Override
    public void update(Input input, Player player) {
        super.update(input, player);
        
        // Handle R key to unlock door
        if (input.wasPressed(Keys.R)) {
            for (Door door : doors) {
                door.unlock();
            }
        }
    }
}