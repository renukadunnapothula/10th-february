public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > getBalance()) {
            throw new InsufficientBalanceException("Savings Account: Insufficient Balance");
        }
        setBalance(getBalance() - amount);
        transactions.add("Withdrawn: " + amount);
    }
}
