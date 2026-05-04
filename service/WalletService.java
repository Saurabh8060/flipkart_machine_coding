package service;

import domain.*;
import repo.UserRepo;
import strategy.*;
import exception.InsufficientBalanceException;

import java.util.*;

public class WalletService {

    private UserRepo repo;
    private int currentDay;
    private User currentUser;
    private Map<String, Integer> orderToCoinsSpent = new HashMap<>();
    
    public WalletService(UserRepo repo) {
        this.repo = repo;
    }

    public void setCurrentDay(int day) {
        this.currentDay = day;
        expireCoins();
    }

    public void login(String userName) {
        if (currentUser != null) {
            throw new RuntimeException("Another user already logged in: " + currentUser.getName());
        }
        currentUser = repo.get(userName);
        System.out.println("user logged in = " + currentUser.getName());
    }

    public void logout() {
        if (currentUser == null) {
         throw new RuntimeException("No user logged in");
        }
        System.out.println("User logged out " + currentUser.getName());
        currentUser = null;
        orderToCoinsSpent.clear();
    }

    private RewardStrategy getStrategy(Tier tier) {
        if (tier == Tier.PLUS) return new PlusStrategy();
        return new RegularStrategy();
    }

    public void earnCoins(String orderId, int amount) {
        RewardStrategy strategy = getStrategy(currentUser.getTier());
        int coins = strategy.calculateCoins(amount);

        currentUser.getWallet().addLast(
                new CoinBatch(coins, currentDay + 30)
        );

        currentUser.getTransactions().add(
                new Transaction(currentDay, TransactionType.CREDIT, coins, orderId, TransactionStatus.COMPLETED)
        );
        System.out.println("Coins earned = " + coins);
    }

    public void spendCoins(String orderId, int coins) {
        for (Transaction t : currentUser.getTransactions()) {
            if (t.getOrderId() != null &&
            t.getOrderId().equals(orderId) &&
            t.getType() == TransactionType.DEBIT &&
            t.getStatus() == TransactionStatus.COMPLETED) {
            throw new RuntimeException("Order already processed: " + orderId);
        }
    }
        int available = getBalance();
        if (available < coins) {
            currentUser.getTransactions().add(
                    new Transaction(currentDay, TransactionType.DEBIT, coins, orderId, TransactionStatus.REJECTED)
            );
            throw new InsufficientBalanceException("Not enough balance");
        }

        int remaining = coins;
        Deque<CoinBatch> wallet = currentUser.getWallet();

        while (remaining > 0) {
            CoinBatch batch = wallet.peekFirst();

            if (batch.getCoins() <= remaining) {
                remaining -= batch.getCoins();
                wallet.pollFirst();
            } else {
                batch.setCoins(batch.getCoins() - remaining);
                remaining = 0;
            }
        }

        currentUser.getTransactions().add(
                new Transaction(currentDay, TransactionType.DEBIT, coins, orderId, TransactionStatus.COMPLETED)
        );
        orderToCoinsSpent.put(orderId, coins);
    }

    public void cancelOrder(String orderId) {

        if (currentUser == null) {
            throw new RuntimeException("No user logged in");
        }

        if (!orderToCoinsSpent.containsKey(orderId)) {
            return; 
        }

        int refundCoins = orderToCoinsSpent.get(orderId);

        currentUser.getWallet().addLast(
            new CoinBatch(refundCoins, currentDay + 30)
        );

        currentUser.getTransactions().add(
            new Transaction(currentDay, TransactionType.REFUND, refundCoins, orderId, TransactionStatus.COMPLETED)
        );

        orderToCoinsSpent.remove(orderId);
    }
    private void expireCoins() {
        Deque<CoinBatch> wallet = currentUser != null ? currentUser.getWallet() : null;
        if (wallet == null) return;

        while (!wallet.isEmpty() && wallet.peekFirst().getExpiryDay() <= currentDay) {
            CoinBatch batch = wallet.pollFirst();

            currentUser.getTransactions().add(
                    new Transaction(currentDay, TransactionType.EXPIRY, batch.getCoins(), null, TransactionStatus.COMPLETED)
            );
        }
    }

    public int getBalance() {
        return currentUser.getWallet().stream().mapToInt(CoinBatch::getCoins).sum();
    }

    public void printTransactions() {
        currentUser.getTransactions().forEach(System.out::println);
    }
    
}