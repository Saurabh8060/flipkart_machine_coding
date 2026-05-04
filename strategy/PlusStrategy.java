package strategy;

public class PlusStrategy implements RewardStrategy {
    public int calculateCoins(int amount) {
        return Math.min((amount / 100) * 4, 100);
    }
}