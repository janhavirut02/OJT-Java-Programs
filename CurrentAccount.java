package janhavi;

public class CurrentAccount extends BankAccount {
    public CurrentAccount(String account, double balance) {
        super(account, balance);
    }
    
    @Override
    public void withdraw (double amount) {
        if (amount <= 0) throw new IllegalArgumentException();

        double rem = getBalance() - amount;
        if (rem < -5000)
            throw new InsufficientBalanceException("Overdraft exceeded!", -5000 - rem);

        setBalance(rem);
        System.out.println("current withdrawl succesfull:" + amount);
    }
}