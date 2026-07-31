public class MonetaryCoin extends Coin{
    private int value;

    public MonetaryCoin(int moneyValue) {
        value = moneyValue;
    }
    public int getValue(){
        return value;
    }
}
