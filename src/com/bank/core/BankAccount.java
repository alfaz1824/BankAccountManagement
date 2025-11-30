package com.bank.core;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
	
	    private double balance;
	    private final long accountNumber;
	    private final List<String> transactionHistory;

	    // Constructor
	    public BankAccount(long accountNumber, double initialBalance) {
	        if (initialBalance < 0) {
	            throw new IllegalArgumentException("Initial balance cannot be negative.");
	        }
	        this.accountNumber = accountNumber;
	        this.balance = initialBalance;
	        this.transactionHistory = new ArrayList<>();
	        this.transactionHistory.add("Account created with initial balance: " + initialBalance);
	    }

	    // --- Core Methods ---

	    public void deposit(double amount) {
	        if (amount <= 0) {
	            throw new IllegalArgumentException("Deposit amount must be positive.");
	        }
	        balance += amount;
	        transactionHistory.add("Deposited: " + amount + ". New Balance: " + balance);
	    }

	    public void withdraw(double amount) {
	        if (amount <= 0) {
	            throw new IllegalArgumentException("Withdrawal amount must be positive.");
	        }
	        if (balance < amount) {
	            throw new IllegalArgumentException("Insufficient funds.");
	        }
	        balance -= amount;
	        transactionHistory.add("Withdrew: " + amount + ". New Balance: " + balance);
	    }

	    // --- Inquiry Methods ---

	    public double getBalance() {
	        return balance;
	    }

	    public List<String> getTransactionHistory() {
	        return new ArrayList<>(transactionHistory); // Return a copy to prevent external modification
	    }
	}