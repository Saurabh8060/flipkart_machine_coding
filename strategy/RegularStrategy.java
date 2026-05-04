package strategy;

public class RegularStrategy implements RewardStrategy {
    public int calculateCoins(int amount) {
        return Math.min((amount / 100) * 2, 50);
    }
}