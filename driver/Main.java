package driver;

import controller.WalletController;
import domain.*;
import repo.UserRepo;
import service.WalletService;

public class Main {
    public static void main(String[] args) {

        UserRepo repo = new UserRepo();

        repo.save(new User("u1", Tier.REGULAR));
        repo.save(new User("u2", Tier.PLUS));

        WalletService service = new WalletService(repo);
        WalletController controller = new WalletController(service);

        controller.setCurrentDay(1);
        controller.login("u1");

        controller.earnCoins("O-101", 3000); 

        controller.setCurrentDay(10);
        controller.earnCoins("O-102", 5000); 

        controller.setCurrentDay(15);
        controller.spendCoins("O-103", 30); 

        controller.setCurrentDay(35);
        controller.checkBalance(); 

        try {
            controller.spendCoins("O-104", 100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        controller.spendCoins("O-105", 40); 

        controller.setCurrentDay(40);
        controller.cancelOrder("O-105");

        controller.viewTransactions();

        controller.logout();
        controller.login("u2");
        controller.earnCoins("O-201", 2000); 
        controller.checkBalance();
    }
}