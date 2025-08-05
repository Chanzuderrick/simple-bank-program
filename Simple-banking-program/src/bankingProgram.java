import java.util.Scanner;

public class bankingProgram {
    // this is a simple bank program
   static  Scanner derrick = new Scanner(System.in);

   static void showBalance(double balance) {
       System.out.println(balance);

   }

   static double deposit() {
       System.out.print("Please deposit an amount:");
       double amount = derrick.nextDouble();

       if (amount < 0) {
           System.out.println("Deposit cannot be negative");
           return 0;
       } else {
           return amount;
       }

   }

   static double withdraw(double balance) {
       System.out.print("Please enter the amount of money you want to withdraw:");
       double amount = derrick.nextDouble();

       if (amount > balance) {
           System.out.println("INSUFFICIENT FUNDS");
           return 0;
       } else if (amount < 0) {
           System.out.println(" Withdraw cannot be negative");
           return 0;
       } else {
           return amount;
       }
       
        
    }
    public static void main(String[] main) {
        //JAVA BANKING PROGRAM
        //DECLARE VARIABLES
        
        double balance = 0;
        boolean isRunning = true;
        int choice;
        
        while (isRunning) {
            System.out.println("*******************");
            System.out.println("BANKING PROGRAM");
            System.out.println("*******************");
            System.out.println("1.SHOW BALANCE");
            System.out.println("2.DEPOSIT");
            System.out.println("3.WITHDRAW");
            System.out.println("4.EXIT");
            System.out.println("*******************");

            //GET AND PROCESS USERS CHOICES
            System.out.print("Enter your choice [1 to 4]:");
            choice = derrick.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("******************");
                    showBalance(balance);
                    break;
                case 2:
                    System.out.println();
                    balance = balance + deposit();
                    break;
                case 3:
                    balance = balance - withdraw(balance);
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("INVALID CHOICE!");
                    break;

            }

        }
        System.out.println("Thank you, have a nice day");

        derrick.close();
    }
    
}
