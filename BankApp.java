import java.util.HashMap;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        HashMap<String, BankAccount> accounts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    System.out.print("1. Savings  2. Current : ");
                    int type = sc.nextInt();

                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();

                    BankAccount acc;
                    if (type == 1)
                        acc = new SavingsAccount(accNo, bal);
                    else
                        acc = new CurrentAccount(accNo, bal);

                    accounts.put(accNo, acc);
                    System.out.println("Account Created!");
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNo = sc.next();

                    System.out.print("Amount: ");
                    double dep = sc.nextDouble();

                    accounts.get(accNo).deposit(dep);
                    System.out.println("Deposited Successfully");
                    break;

                case 3:
                    try {
                        System.out.print("Account Number: ");
                        accNo = sc.next();

                        System.out.print("Amount: ");
                        double w = sc.nextDouble();

                        accounts.get(accNo).withdraw(w);
                        System.out.println("Withdrawal Successful");
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    System.out.println("Balance: " + accounts.get(accNo).getBalance());
                    break;

                case 5:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    accounts.get(accNo).showTransactions();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;
            }
        }
    }
}
