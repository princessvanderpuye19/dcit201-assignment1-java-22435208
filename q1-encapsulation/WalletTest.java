/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 1 (Encapsulation)
 */

public class WalletTest {
    
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Alice", "0241234567", "6754");
        MoMoWallet wallet2 = new MoMoWallet("Bob", "0549886793", "6658");

        if (wallet1.deposit(6000.0)){
        System.out.println("successfully deposited into wallet1. Current balance: " + wallet1.getBalance());
        }

       if  (wallet1.deposit (-50.0)){
        System.out.println("Error: Deposit amount must be more than zero");
       }
    
       if  (wallet1.withdraw(200.0, "6754")){
        System.out.println("successfully withdrawn from wallet1. Current balance: " + wallet1.getBalance());
       }

       if (wallet1.withdraw(6500.0, "6754")){
        System.out.println("Error: Withdrawal amount exceeds daily limit");
       }

        if (wallet1.withdraw(2000.0, "6704")){
        System.out.println("Error: pin is incorrect");
        }

       if  (wallet1.transfer(wallet2, 1000.0, "6754")){
        System.out.println("successfully transferred from wallet1 to wallet2. Wallet 1 Balance: " + wallet1.getBalance());
        System.out.println("Wallet 2 Balance after receiving transfer: " + wallet2.getBalance());
       }

        if (wallet1.transfer(wallet2, 4000.0, "6754")){
        System.out.println("Error: Transfer amount exceeds daily limit");
        }
        
        if (wallet1.transfer(wallet1, 200.0, "6754")){
            System.out.println("Error: cannot transfer to the same wallet.");
        }

        if (wallet2.changePin("6658", "7772")){
        System.out.println("Successfully changed PIN (6658->7772)");
        }

        if (wallet2.changePin("6658", "9954")){
            System.out.println("Error: Old PIN is no longer valid.");
        }

        try {
            MoMoWallet wallet3 = new MoMoWallet("Charlie", "024123456", "1934");
            System.out.println("Wallet 3 balance: " + wallet3.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Phone number must be exactly ten digits");
        }

        System.out.println("Final Wallet States");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
    
}