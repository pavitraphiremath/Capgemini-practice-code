//Wallet App
package Demos;
class DigitalWallet {

    private double balance;
    private double dailyLimit;
    
    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money added: ₹" + amount);
        }
    }

    public void setDailyLimit(double limit) {
        if (limit > 0) {
            dailyLimit = limit;
            System.out.println("Daily limit set to ₹" + limit);
        }
    }
    public void transferMoney(double amount) {
        if (amount > dailyLimit) {
            System.out.println("Daily limit exceeded → Transfer failed");
        } else if (amount > balance) {
            System.out.println("Insufficient balance → Transfer failed");
        } else {
            balance -= amount;
            System.out.println("Transfer successful: ₹" + amount);
        }
    }
    public void checkBalance() {
        System.out.println("Wallet balance: ₹" + balance);
    }
}

public class oops_encapsulation {
    public static void main(String[] args) {

        DigitalWallet wallet = new DigitalWallet();

        wallet.addMoney(10000);
        wallet.setDailyLimit(5000);
        wallet.transferMoney(6000);
        wallet.checkBalance();
    }
}