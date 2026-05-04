package controller;

import service.WalletService;

public class WalletController {

    private WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    public void setCurrentDay(int day) {
        service.setCurrentDay(day);
        System.out.println("Current day = " + day);
    }
    
    public void login(String user) { service.login(user); }
    public void logout() { service.logout(); }
    public void earnCoins(String orderId, int amount) { service.earnCoins(orderId, amount); }
    public void spendCoins(String orderId, int coins) { service.spendCoins(orderId, coins); }
    public void cancelOrder(String orderId) { service.cancelOrder(orderId); }
    public void checkBalance() { System.out.println("User balance " + service.getBalance()); }
    public void viewTransactions() { service.printTransactions(); }
}