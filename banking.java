import java.util.Scanner;

public class banking {
    static Scanner money = new Scanner(System.in);
    public static void main(String[] args) {


        double balance = 10000;
        int choice;
        boolean isRunning = true;
while (isRunning){
    System.out.println("****************");
    System.out.println("BANKING PROGRAM");
    System.out.println("****************");
    System.out.println("1. SHOW BALANCE");
    System.out.println("2, DEPOSIT");
    System.out.println("3. WITHDRAW");
    System.out.println("4.EXIT");
    System.out.println("****************");

    System.out.print("Enter your choice: ");
    choice= money.nextInt();

    switch (choice){
        case 1 -> showBalance(balance);
        case 2 ->balance =balance+deposit();
        case 3 -> balance =balance-withdraw();
        case 4 -> isRunning=false;
        default -> System.out.println("INVALID CHOICE");
    }


}
    money.close();
    }

    static void showBalance(double balance){
        System.out.printf("%.2f\n", balance);
    }



     static double deposit() {
         double amount;
         double balance = 10000;
         System.out.println("Your choice is the Deposit: ");
         System.out.println("Enter the amount You are going to Deposit: ");
         amount = money.nextDouble();
        if(amount >1000){
            System.out.println("You are deposit large amount");
            return 0;
        } else if(amount>100) {
            System.out.println("You are deposit Small amount");
            return 0;
        }else {
            return amount;
        }
     }


    static  double withdraw(){
        System.out.println("You are choose Withdraw");
        System.out.println("Enter your withdraw amount: ");
        double amount;
        double balance = 10000;
        amount=money.nextDouble();
        if(amount >1000 && amount>balance){
            System.out.println("You are Withdraw large amount");
            System.out.println("INSUFFICIENT BALANCE");

        } else if(amount>100) {
            System.out.println("You are Deposit Small amount");
            System.out.println("Amount can't be nagative");

        }else {
            return amount;
        }
        return amount;
    }

}
