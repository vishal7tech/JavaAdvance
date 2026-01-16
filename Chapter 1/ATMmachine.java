import java.util.*;

public class ATMmachine {
    public static void main(String args[]) {
        int balance = 20000, withdraw, deposit, num, ac, pin, transferAmount, recipientBalance = 10000;
        List<String> miniStatement = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to SBI ATM machine");
        System.out.print("Please Enter your Account number: ");
        ac = sc.nextInt();
        System.out.print("Enter PIN: ");
        pin = sc.nextInt();

        while (true) {
            System.out.println("Welcome to ATM machine");
            System.out.println("1.Withdraw");
            System.out.println("2.Deposit");
            System.out.println("3.Check Balance");
            System.out.println("4.Transfer Fund");
            System.out.println("5.Mini Statement");
            System.out.println("6.Exit");

            num = sc.nextInt();

            switch (num) {
                case 1: // Withdraw
                    System.out.print("Enter the amount to withdraw: ");
                    withdraw = sc.nextInt();

                    if (balance >= withdraw) {
                        balance -= withdraw;
                        System.out.println("Balance amount is: " + balance);
                        System.out.println("Please collect your money");
                        miniStatement.add("Withdrawn: " + withdraw);
                    } else {
                        System.out.println("You don't have enough money for withdrawal");
                    }
                    System.out.println("");
                    break;

                case 2: // Deposit
                    System.out.print("Enter amount to deposit: ");
                    deposit = sc.nextInt();
                    balance += deposit;
                    System.out.println("Balance amount is: " + balance);
                    System.out.println("Money has been deposited successfully");
                    miniStatement.add("Deposited: " + deposit);
                    System.out.println("");
                    break;

                case 3: // Check Balance
                    System.out.println("Balance of your account is: " + balance);
                    System.out.println("");
                    break;

                case 4: // Transfer Fund
                    System.out.print("Enter recipient account number: ");
                    int recipientAccount = sc.nextInt(); // Just to simulate the input
                    System.out.print("Enter amount to transfer: ");
                    transferAmount = sc.nextInt();

                    if (balance >= transferAmount) {
                        balance -= transferAmount;
                        recipientBalance += transferAmount;
                        System.out.println("Transferred " + transferAmount + " to account: " + recipientAccount);
                        System.out.println("Your new balance is: " + balance);
                        miniStatement.add("Transferred: " + transferAmount + " to Account " + recipientAccount);
                    } else {
                        System.out.println("You don't have enough balance for the transfer");
                    }
                    System.out.println("");
                    break;

                case 5: // Mini Statement
                    System.out.println("Mini Statement:");
                    if (miniStatement.isEmpty()) {
                        System.out.println("No transactions available.");
                    } else {
                        for (String transaction : miniStatement) {
                            System.out.println(transaction);
                        }
                    }
                    System.out.println("");
                    break;

                case 6: // Exit
                    System.exit(0);
                    System.out.println("");
            }
        }
    }
}
