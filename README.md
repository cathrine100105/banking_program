This Java Banking Program simulates a simple console-based banking system where the user can check their balance, deposit money, withdraw money, or exit the application. The program begins by creating a single Scanner object to read user input, and it initializes a default account balance of 10,000. A while loop is used to repeatedly display the banking menu and accept user choices until the user decides to exit. Inside the loop, the menu displays four options: show balance, deposit, withdraw, and exit. The user enters a number, and a switch statement processes the selected action. If the user chooses to show the balance, the program calls the showBalance() method, which prints the current balance formatted to two decimal places. If the user chooses to deposit, the program calls the deposit() method, which asks the user for an amount. The method checks the deposit amount and prints messages such as “large amount” or “small amount” depending on the value. Only valid amounts are returned and added to the main balance. The withdrawal process works similarly: the withdraw() method prompts for the withdrawal amount, checks if the amount exceeds the account balance, and displays appropriate warnings like "INSUFFICIENT BALANCE" or "Amount can't be negative." Only valid amounts are returned and deducted from the main balance. The program continues to run until option 4 is selected, which sets isRunning to false, ending the loop and closing the Scanner. Overall, this program demonstrates loops, condition handling, methods, return values, and structured console interaction to build a basic but functional banking system in Java.

Features:
    1.  Check Balance – View the current account balance anytime.
    2.  Deposit & Withdraw Money – Add or remove money with validation for incorrect or large amounts.
    3.  Menu-Driven Banking System – Simple interface with continuous operations until the user exits.

Technologies used: 
1. Java (Core Java)
2. OOP (Classes, Objects, Methods)

