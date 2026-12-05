package janhavi;

public class TEST_MAIN {

    public static void main(String[] args) {

        BankAccount[] accounts = {
            new SavingsAccount("S101", 2500),
            new CurrentAccount("C101", 1000)
        };

        double[] amounts = {2000, 5000};

        for (BankAccount account : accounts) {

            for (double amount : amounts) {

                try {

                    System.out.println("Account: " + account.getAccountNumber());

                    account.withdraw(amount);

                    System.out.println("Balance: " + account.getBalance());

                }
                catch (InsufficientBalanceException e) {

                    System.out.println("Error: " + e.getMessage());

                    System.out.println("Deficit: " + e.getDeficit());
                }
                catch (IllegalArgumentException e) {

                    System.out.println(e.getMessage());
                }
            }
        }
    }
}