// Name: Philemon Agyei | ID: 22485881 | Question 1 Test
public class WalletTest {
    public static void main(String[] args) {
        MobileWallet w1 = new MobileWallet("Philemon Agyei", "0241234567", "1234");
        MobileWallet w2 = new MobileWallet("Ama Mensah", "0559876543", "4321");
        System.out.println("Deposit 1500: " + w1.deposit(1500.0));
        System.out.println("Deposit -50: " + w1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + w1.withdraw(200.0, "9999"));
        System.out.println("Withdraw 300: " + w1.withdraw(300.0, "1234"));
        System.out.println("Transfer 400: " + w1.transfer(w2, 400.0, "1234"));
        System.out.println("Change PIN: " + w1.changePin("1234", "2468"));
        System.out.println(w1);
        System.out.println(w2);
    }
}
