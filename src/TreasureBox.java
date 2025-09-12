public class TreasureBox extends Entity {
    private final int coinValue;
    
    public TreasureBox(double x, double y, int coinValue) {
        super(x, y, Constants.TREASURE_BOX_IMAGE);
        this.coinValue = coinValue;
    }
    
    public int getCoinValue() { 
        return coinValue; 
    }
}