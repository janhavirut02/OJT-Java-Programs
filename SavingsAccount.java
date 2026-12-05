package janhavi;

class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        double remaining = getBalance() - amount;

        if (remaining < 1000) {

            double deficit = 1000 - remaining;

            throw new InsufficientBalanceException(
                "Minimum balance of 1000 required",
                deficit
            );
        }

        setBalance(remaining);

        System.out.println("Savings withdrawal successful: " + amount);
    }
}