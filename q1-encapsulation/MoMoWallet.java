/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 1 - Encapsulation
 */

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                "Phone number must contain 10 digits and start with 0."
            );
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                "PIN must contain exactly 4 digits."
            );
        }

        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Owner name cannot be empty."
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
        public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Deposit failed: Amount must be positive.");
            return false;
        }

        balance += amount;
        transactionCount++;

        System.out.printf("Deposit successful: GHS %.2f%n", amount);
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {

        if (enteredPin == null || !enteredPin.equals(pin)) {
            System.out.println("Withdrawal failed: Incorrect PIN.");
            return false;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Withdrawal failed: Amount must be positive.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance.");
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Withdrawal failed: Daily limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        System.out.printf("Withdrawal successful: GHS %.2f%n", amount);
        return true;
    }
        public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {

        if (receiver == null) {
            System.out.println("Transfer failed: Receiver does not exist.");
            return false;
        }

        if (receiver == this) {
            System.out.println("Transfer failed: Cannot transfer to the same wallet.");
            return false;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Transfer failed: Amount must be positive.");
            return false;
        }

        if (withdraw(amount, enteredPin)) {
            receiver.deposit(amount);

            System.out.printf(
                "Transfer successful: GHS %.2f sent to %s.%n",
                amount,
                receiver.ownerName
            );

            return true;
        }

        System.out.println("Transfer failed.");
        return false;
    }
        public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !oldPin.equals(pin)) {
            System.out.println("PIN change failed: Incorrect old PIN.");
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("PIN change failed: New PIN must contain exactly 4 digits.");
            return false;
        }

        if (newPin.equals(oldPin)) {
            System.out.println("PIN change failed: New PIN must be different.");
            return false;
        }

        pin = newPin;

        System.out.println("PIN changed successfully.");
        return true;
    }
        public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }
        @Override
    public String toString() {
        return String.format(
            "%s (%s): GHS %.2f",
            ownerName,
            getMaskedPhone(),
            balance
        );
    }
}
