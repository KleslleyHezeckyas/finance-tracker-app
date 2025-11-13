package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import entities.Expense;
import java.util.Locale;

public class SmartExpenseManager {

    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);
        List<Expense> expenses = new ArrayList<>();
        Locale.setDefault(Locale.US);

        int option;

        do{
            System.out.println("\n=== PERSONAL EXPENSE TRACKER ===");
            System.out.println("1 - Add expense");
            System.out.println("2 - List expenses");
            System.out.println("3 - Remove expense");
            System.out.println("4 - Show total spent");
            System.out.println("0 - Exit");
            System.out.println("Choose an option:");
            option = sc.nextInt();
            sc.nextLine();

            switch (option){
                case 1:
                    System.out.print("Expense description: ");
                    String description = sc.nextLine();

                    System.out.println("Expense amount: $");
                    double amount = sc.nextDouble();

                    expenses.add(new Expense(description, amount));
                    System.out.println("Expense successfulley added!");
                    break;

                case 2:
                    if (expenses.isEmpty()){
                        System.out.println("No expenses recorded.");
                    }else{
                        System.out.println("\n--- LIST OF EXPENSES ---");
                        for(int i = 0; i < expenses.size(); i++){
                            System.out.println((i + 1) + ". " + expenses.get(i));
                        }
                    }
                    break;

                case 3:
                    if(expenses.isEmpty()){
                        System.out.println("No expenses to remove");
                    }else{
                        System.out.println("Enter the number of the expense you want to remove: ");
                        for (int i = 0; i < expenses.size(); i++){
                            System.out.println((i + 1 )+ ". " + expenses.get(i));
                        }
                        int removeIndex = sc.nextInt();
                        if (removeIndex > 0 && removeIndex <= expenses.size()){
                            expenses.remove(removeIndex - 1);
                            System.out.println("Expenses removed successfully! ");
                        }else{
                            System.out.println("Invalid number");
                        }
                    }
                    break;

                case 4:
                    double total = 0;
                    for(Expense e : expenses){
                        total += e.getAmount();
                    }
                    System.out.printf("Total spent: $%.2f%n ", total);
                    break;

                case 0:
                    System.out.println("Exiting the system...");

                default:
                    System.out.println("Invalid option!");
                    break;
            }

        } while (option != 0);

        sc.close();
    }
}