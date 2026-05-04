package domain;

public class Transaction {
    private int day;
    private TransactionType type;
    private int coins;
    private String orderId;
    private TransactionStatus status;

    public Transaction(int day, TransactionType type, int coins, String orderId, TransactionStatus status) {
        this.day = day;
        this.type = type;
        this.coins = coins;
        this.orderId = orderId;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public int getCoins() {
        return coins;
    }

    public int getDay() {
        return day;
    }
    @Override
    public String toString() {
        return "[Day " + day + "] " + type + " " + coins +
            (orderId != null ? " (" + orderId + ")" : "") +
            " - " + status;
    }
}