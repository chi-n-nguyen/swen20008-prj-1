public class RunGame {
    public static void main(String[] args) {
        try {
            System.out.println("Starting Shadow Dungeon...");
            ShadowDungeon.main(args);
        } catch (Exception e) {
            System.err.println("Error starting game: " + e.getMessage());
            System.err.println("Failed to initialize Shadow Dungeon. Please check your configuration files.");
        }
    }
}