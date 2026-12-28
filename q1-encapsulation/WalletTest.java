// Kyei Jonathan Kwabena, 22487168, Question 1 - -WalletTest 
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        System.out.println("Deposit 6000 into Ama: " + ama.deposit(6000));
        System.out.println("Deposit -100 into Ama: " + ama.deposit(-100));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(200, "0000"));
        System.out.println("Withdraw 500 with right PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kwame: " + ama.transfer(kwame, 1000, "1234"));
        System.out.println("Withdraw more than balance: " + ama.withdraw(9000, "1234"));
        System.out.println("Withdraw over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN from 1234 to 5678: " + ama.changePin("1234", "5678"));

        // Test invalid phone number
        try {
            MoMoWallet badWallet = new MoMoWallet("Test", "12345", "1111");
            System.out.println(badWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Final wallets:");
        System.out.println(ama);
        System.out.println(kwame);
    }
}
            