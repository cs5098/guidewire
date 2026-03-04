
package com.example.bank;

import java.util.ArrayList;
import java.util.Scanner;
 
public class TransactionHistory {
 
 
	    static double balance = 0;
	    static ArrayList<String> history = new ArrayList<>();
	    static Scanner sc = new Scanner(System.in);
 
	    public static void main(String[] args) {
 
	        while (true) {
	            System.out.println("\n--- BANKING SYSTEM ---");
	            System.out.println("1. Balance");
	            System.out.println("2. Deposit");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Transaction History");
	            System.out.println("5. Exit");
	            System.out.print("Choose: ");
 
	            int choice = sc.nextInt();
 
	            switch (choice) {
	                case 1 -> showBalance();
	                case 2 -> deposit();
	                case 3 -> withdraw();
	                case 4 -> showHistory();
	                case 5 -> {
	                    System.out.println("Thank you!");
	                    return;
	                }
	                default -> System.out.println("Invalid option!");
	            }
	        }
	    }
 
	    static void showBalance() {
	        System.out.println("Current Balance: " + balance);
	    }
 
	    static void deposit() {
	        System.out.print("Enter amount to deposit: ");
	        double amount = sc.nextDouble();
 
	        if (amount > 0) {
	            balance += amount;
	            history.add("Deposited: " + amount);
	            System.out.println("Deposited successfully.");
	        } else {
	            System.out.println("Invalid amount!");
	        }
	    }
 
	    static void withdraw() {
	        System.out.print("Enter amount to withdraw: ");
	        double amount = sc.nextDouble();
 
	        if (amount > balance) {
	            System.out.println("Insufficient balance!");
	        } else if (amount <= 0) {
	            System.out.println("Invalid amount!");
	        } else {
	            balance -= amount;
	            history.add("Withdrawn: " + amount);
	            System.out.println("Withdrawn successfully.");
	        }
	    }
 
	    static void showHistory() {
	        System.out.println("--- Transaction History ---");
 
	        if (history.isEmpty()) {
	            System.out.println("No transactions yet.");
	        } else {
	            for (String h : history) {
	                System.out.println(h);
	            }
	        }
	    }
}