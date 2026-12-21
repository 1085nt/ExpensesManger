package com.nyam;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ExpenseManager manager = new ExpenseManager();
            boolean running = true;
            while (running) {
                System.out.println("-------Expenses-------");
                System.out.println("1.Add a Expense");
                System.out.println("2.View all Expenses");
                System.out.println("3.Update Expense");
                System.out.println("4.Delet an Expense");
                System.out.println("5.show total Expense");
                System.out.println("6.Exit");

                System.out.print("chose one : ");
                int chose = sc.nextInt();

                switch (chose) {
                    case 1:
                        System.out.print("enter the amount : ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("enter the category : ");
                        String category = sc.nextLine();
                        manager.addExpense(amount, category);
                        System.out.println("the expense added");
                        System.out.println();
                        break;
                    case 2:
                        manager.view();
                        System.out.println();
                        break;
                    case 3:
                        System.out.print("Enter the id : ");
                        int id = sc.nextInt();
                        System.out.print("enter the amount : ");
                        double newamount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("enter the category : ");
                        String newcategory = sc.nextLine();
                        manager.updateExences(id, newamount, newcategory);
                        System.out.println("the expense is updated");
                        System.out.println();
                        break;
                    case 4:
                        System.out.print("Enter the id : ");
                        int deletId = sc.nextInt();
                        sc.nextLine();
                        if (manager.delete(deletId)) {
                            System.out.println("Expense Delete");
                        } else {
                            System.out.println("No Expense found with this id : " + deletId);
                        }
                        break;
                    case 5:
                        System.out.println("Total Expense : " + manager.total());
                        System.out.println();
                        break;
                    case 6:
                        running = false;
                        System.out.println("you are out");
                        break;
                    default:
                        System.out.println("chose any one of the above");
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }
}