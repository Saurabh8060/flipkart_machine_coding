package domain;

import java.util.*;

public class User {
    private String name;
    private Tier tier;
    private Deque<CoinBatch> wallet = new LinkedList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public User(String name, Tier tier) {
        this.name = name;
        this.tier = tier;
    }

    public String getName() { return name; }
    public Tier getTier() { return tier; }
    public Deque<CoinBatch> getWallet() { return wallet; }
    public List<Transaction> getTransactions() { return transactions; }
}