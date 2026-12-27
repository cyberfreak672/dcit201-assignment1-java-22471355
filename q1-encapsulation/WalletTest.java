// Name: Keith Annang Gogoh
// Student ID: 22471355
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Asante", "0559876543", "5678");

        System.out.println("MOBILE MONEY WALLET TEST");
        System.out.println("------------------------");

        System.out.println("Valid deposit: "
                + wallet1.deposit(10000));

        System.out.println("Negative deposit: "
                + wallet1.deposit(-100));

        System.out.println("Zero deposit: "
                + wallet1.deposit(0));

        System.out.println("Withdrawal with wrong PIN: "
                + wallet1.withdraw(500, "9999"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1500, "1234"));

        System.out.println("Withdrawal larger than balance: "
                + wallet1.withdraw(20000, "1234"));

        System.out.println("Withdrawal exceeding daily limit: "
                + wallet1.withdraw(3000, "1234"));

        System.out.println("Negative withdrawal: "
                + wallet1.withdraw(-100, "1234"));

        System.out.println("Zero withdrawal: "
                + wallet1.withdraw(0, "1234"));

        System.out.println("Transfer to same wallet: "
                + wallet1.transfer(wallet1, 100, "1234"));

        System.out.println("Transfer to null wallet: "
                + wallet1.transfer(null, 100, "1234"));

        System.out.println("PIN change with wrong old PIN: "
                + wallet1.changePin("9999", "4321"));

        System.out.println("Change to invalid PIN: "
                + wallet1.changePin("1234", "12"));

        System.out.println("Successful PIN change: "
                + wallet1.changePin("1234", "4321"));

        System.out.println("Withdrawal using old PIN: "
                + wallet1.withdraw(100, "1234"));

        System.out.println("Withdrawal using new PIN: "
                + wallet1.withdraw(100, "4321"));

        try {
            new MoMoWallet("Invalid User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Invalid User", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\nWALLET INFORMATION");
        System.out.println("Owner: " + wallet1.getOwnerName());
        System.out.println("Phone: " + wallet1.getPhoneNumber());
        System.out.println("Masked phone: " + wallet1.getMaskedPhone());
        System.out.println("Balance: " + wallet1.getBalance());

        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println("Transactions: "
                + wallet1.getTransactionCount());

        System.out.println(wallet2);
        System.out.println("Transactions: "
                + wallet2.getTransactionCount());
    }
}