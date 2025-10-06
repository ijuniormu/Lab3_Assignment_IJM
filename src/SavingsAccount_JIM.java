public class SavingsAccount_JIM extends BankAccount_JIM {
    private static final double MINIMUM_BALANCE = 50.0;

    public SavingsAccount_JIM(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        if (initialBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                    "Savings account must start with at least $" + MINIMUM_BALANCE);
        }
    }

    // Prevent the account to go below $50
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (getBalance() - amount < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                    "Reminder: balance cannot fall below $" + MINIMUM_BALANCE + " for SavingsAccount.");
        }
        super.withdraw(amount);
    }
}
