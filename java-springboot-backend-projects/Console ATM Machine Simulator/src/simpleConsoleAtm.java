import java.util.Scanner;

public class simpleConsoleAtm {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double currentBalance = 0.0;
        int choice;

        System.out.println("Welcome to the Simple Console ATM!");

        while (true) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Your current balance is: %.2f Taka%n", currentBalance);
                    break;

                case 2:
                    System.out.print("Enter the amount to deposit: ");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount <= 0) {
                        System.out.println("Deposit amount must be positive!");
                    } else {
                        currentBalance += depositAmount;
                        System.out.printf("Successfully deposited %.2f Taka.%n", depositAmount);
                    }
                    break;

                case 3:
                    System.out.print("Enter the amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();

                    if (withdrawAmount <= 0) {
                        System.out.println("Withdrawal amount must be positive!");
                    } else if (withdrawAmount > 100) {
                        System.out.println("You can withdraw a maximum of 100 Taka per transaction!");
                    } else if (withdrawAmount > currentBalance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        currentBalance -= withdrawAmount;
                        System.out.printf("Successfully withdrew %.2f Taka.%n", withdrawAmount);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM! Goodbye.");
                    scanner.close();
                    return; // exits the program

                default:
                    System.out.println("Invalid choice! Please select a valid option in between (1-4).");
                    break;
            }
        }
    }
}
