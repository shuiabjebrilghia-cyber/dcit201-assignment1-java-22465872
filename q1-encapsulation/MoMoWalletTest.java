/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 1 - Encapsulation Test
 */

public class MoMoWalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
            "Ama Mensah",
            "0241234567",
            "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "Kwame Asante",
            "0559876543",
            "5678"
        );

        System.out.println("INITIAL WALLETS");
        System.out.println(wallet1);
        System.out.println(wallet2);
                System.out.println("\nDEPOSIT TESTS");

        wallet1.deposit(2000);
        wallet1.deposit(0);
        wallet1.deposit(-500);

        System.out.println("\nWALLET AFTER DEPOSITS");
        System.out.println(wallet1);
                System.out.println("\nWITHDRAWAL TESTS");

        wallet1.withdraw(500, "9999");
        wallet1.withdraw(500, "1234");
        wallet1.withdraw(3000, "1234");

        System.out.println("\nWALLET AFTER WITHDRAWALS");
        System.out.println(wallet1);
                System.out.println("\nTRANSFER TESTS");

        wallet1.transfer(wallet2, 400, "1234");
        wallet1.transfer(wallet2, 5000, "1234");
        wallet1.transfer(wallet1, 100, "1234");

        System.out.println("\nWALLETS AFTER TRANSFERS");
        System.out.println(wallet1);
        System.out.println(wallet2);
                System.out.println("\nPIN CHANGE TESTS");

        wallet1.changePin("0000", "4321");
        wallet1.changePin("1234", "4321");
        wallet1.changePin("4321", "1234");

        wallet1.withdraw(100, "1234");

        System.out.println("\nWALLET AFTER PIN CHANGE");
        System.out.println(wallet1);
                System.out.println("\nDAILY LIMIT TEST");

        wallet2.deposit(7000);
        wallet2.withdraw(4000, "5678");
        wallet2.withdraw(1500, "5678");

        System.out.println("\nWALLET AFTER DAILY LIMIT TEST");
        System.out.println(wallet2);
                System.out.println("\nINVALID PHONE NUMBER TEST");

        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                "Invalid User",
                "12345",
                "1234"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Wallet creation rejected: " + e.getMessage());
        }
    }
}