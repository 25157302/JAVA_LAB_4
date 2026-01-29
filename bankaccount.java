import java.util.Scanner;

public class bankaccount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 0;
        int choice;

        System.out.println("Select Account Type:");
        System.out.println("1. Standard Account");
        System.out.println("2. Premium Account");
        int accountType = sc.nextInt();

        System.out.print("Enter amount to deposit: ");
        double deposit = sc.nextDouble();
        balance = balance + deposit;

        System.out.println("Current Balance: Rs " + balance);

        System.out.print("Enter amount to withdraw: ");
        double withdraw = sc.nextDouble();

        if (accountType == 2) {
            // Premium account
            if (withdraw <= 1000000 && withdraw <= balance) {
                balance = balance - withdraw;
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Withdrawal limit exceeded or insufficient balance.");
            }
        }
        else if (accountType == 1) {
            // Standard account
            if (withdraw <= 100000 && withdraw <= balance) {
                balance = balance - withdraw;
                System.out.println("Withdrawal successful. No charges applied.");
            }
            else if (withdraw > 100000 && withdraw <= 500000 && withdraw <= balance) {
                double penalty = withdraw * 0.0005;
                balance = balance - withdraw - penalty;
                System.out.println("Withdrawal successful.");
                System.out.println("Penalty charged: Rs " + penalty);
            }
            else {
                System.out.println("Withdrawal not allowed.");
            }
        }
        else {
            System.out.println("Invalid account type selected.");
        }

        System.out.println("Final Balance: Rs " + balance);
    }
}
