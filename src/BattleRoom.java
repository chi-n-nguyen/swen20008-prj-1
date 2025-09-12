import bagel.*;
import bagel.util.Point;
import java.util.Properties;

public class BattleRoom extends Room {
    private boolean enemiesDefeated;
    private boolean playerLeftPrimaryDoor;
    
    public BattleRoom(GameState roomType, Properties gameProps, Properties messageProps) {
        super(roomType, gameProps, messageProps);
        this.enemiesDefeated = false;
        this.playerLeftPrimaryDoor = false;
    }
    
    @Override
    protected void initializeRoom() {
        String roomSuffix = (roomType == GameState.BATTLE_ROOM_A) ? "A" : "B";
        
        // Add doors - parse only x,y coordinates
        String[] primaryDoorData = gameProps.getProperty("primarydoor." + roomSuffix).split(",");
        Point primaryDoorPos = new Point(Double.parseDouble(primaryDoorData[0]), Double.parseDouble(primaryDoorData[1]));
        
        String[] secondaryDoorData = gameProps.getProperty("secondarydoor." + roomSuffix).split(",");
        Point secondaryDoorPos = new Point(Double.parseDouble(secondaryDoorData[0]), Double.parseDouble(secondaryDoorData[1]));
        
        GameState prevRoom = (roomType == GameState.BATTLE_ROOM_A) ? GameState.PREP_ROOM : GameState.BATTLE_ROOM_A;
        GameState nextRoom = (roomType == GameState.BATTLE_ROOM_A) ? GameState.BATTLE_ROOM_B : GameState.END_ROOM;
        
        doors.add(new Door(primaryDoorPos.x, primaryDoorPos.y, prevRoom));
        doors.add(new Door(secondaryDoorPos.x, secondaryDoorPos.y, nextRoom));
        
        // Add enemy
        Point enemyPos = IOUtils.parseCoords(gameProps.getProperty("keyBulletKin." + roomSuffix));
        enemies.add(new KeyBulletKin(enemyPos.x, enemyPos.y));
        
        // Add walls if they exist
        String wallData = gameProps.getProperty("wall." + roomSuffix);
        if (!wallData.equals("0")) {
            String[] wallCoords = wallData.split(";");
            for (String coord : wallCoords) {
                Point wallPos = IOUtils.parseCoords(coord);
                walls.add(new Wall(wallPos.x, wallPos.y));
            }
        }
        
        // Add rivers if they exist
        String riverData = gameProps.getProperty("river." + roomSuffix);
        if (!riverData.equals("0")) {
            String[] riverCoords = riverData.split(";");
            for (String coord : riverCoords) {
                Point riverPos = IOUtils.parseCoords(coord);
                rivers.add(new River(riverPos.x, riverPos.y));
            }
        }
        
        // Add treasure boxes if they exist
        String treasureData = gameProps.getProperty("treasurebox." + roomSuffix);
        if (!treasureData.equals("0")) {
            String[] treasureEntries = treasureData.split(";");
            for (String entry : treasureEntries) {
                String[] parts = entry.split(",");
                double x = Double.parseDouble(parts[0]);
                double y = Double.parseDouble(parts[1]);
                int coinValue = Integer.parseInt(parts[2]);
                treasureBoxes.add(new TreasureBox(x, y, coinValue));
            }
        }
    }
    
    @Override
    public void update(Input input, Player player) {
        // Only apply door locking logic if enemies haven't been defeated yet
        if (!enemiesDefeated) {
            // Check if player left primary door
            if (!playerLeftPrimaryDoor && !player.collidesWith(doors.get(0))) {
                playerLeftPrimaryDoor = true;
                lockAllDoors();
            }
        }
        
        super.update(input, player);
        
        // Enemy defeat logic is now handled in handlePlayerCollisions method
    }
    
    private void lockAllDoors() {
        for (Door door : doors) {
            door.lock();
        }
    }
    
    @Override
    protected void handlePlayerCollisions(Player player) {
        super.handlePlayerCollisions(player);
        
        // Check if player touches any enemy - remove enemy and unlock doors
        for (int i = enemies.size() - 1; i >= 0; i--) {
            KeyBulletKin enemy = enemies.get(i);
            if (player.collidesWith(enemy)) {
                enemies.remove(i); // Remove the enemy when touched
                if (enemies.isEmpty() && !enemiesDefeated) {
                    enemiesDefeated = true;
                    unlockAllDoors();
                }
                break; // Only need to check once per frame
            }
        }
    }
    
    public boolean isCleared() {
        return enemiesDefeated;
    }
}