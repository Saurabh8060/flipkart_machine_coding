package domain;

public class CoinBatch {
    private int coins;
    private int expiryDay;

    public CoinBatch(int coins, int expiryDay) {
        this.coins = coins;
        this.expiryDay = expiryDay;
    }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }
    public int getExpiryDay() { return expiryDay; }
}