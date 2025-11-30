package com.bank.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BankAccountTest {

    private BankAccount account;
    private final long TEST_ACCOUNT_NUMBER = 123456789;
    private final double INITIAL_BALANCE = 100.00;

    // Setup method run before *each* test method
    @BeforeEach
    void setUp() {
        // Initialize a fresh BankAccount object before every test
        account = new BankAccount(TEST_ACCOUNT_NUMBER, INITIAL_BALANCE);
    }

    // --- Test Cases for Deposit ---

    @Test
    void deposit_ShouldIncreaseBalance() {
        double depositAmount = 50.00;
        account.deposit(depositAmount);
        double expectedBalance = INITIAL_BALANCE + depositAmount;

        // Assertion to check if the balance is updated correctly
        assertEquals(expectedBalance, account.getBalance(), "Balance should reflect the successful deposit.");
    }

    @Test
    void deposit_ShouldThrowExceptionForNegativeAmount() {
        // Assertion to check if the correct exception is thrown for invalid input
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-10.00);
        }, "Should throw IllegalArgumentException for negative deposit.");
    }

    // --- Test Cases for Withdrawal ---

    @Test
    void withdraw_ShouldDecreaseBalance() {
        double withdrawAmount = 25.00;
        account.withdraw(withdrawAmount);
        double expectedBalance = INITIAL_BALANCE - withdrawAmount;

        assertEquals(expectedBalance, account.getBalance(), "Balance should reflect the successful withdrawal.");
    }

    @Test
    void withdraw_ShouldThrowExceptionForInsufficientFunds() {
        // Try to withdraw more than the initial balance
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(200.00);
        }, "Should throw IllegalArgumentException for insufficient funds.");
    }

    // --- Test Case for Balance Inquiry ---

    @Test
    void getBalance_ShouldReturnInitialBalance() {
        // Check the initial state of the account
        assertEquals(INITIAL_BALANCE, account.getBalance(), "Balance should be the initial balance after setup.");
    }

    // --- Test Case for Transaction History ---

    @Test
    void getTransactionHistory_ShouldContainCorrectEntries() {
        double depositAmount = 75.00;
        double withdrawAmount = 25.00;

        account.deposit(depositAmount);
        account.withdraw(withdrawAmount);

        List<String> history = account.getTransactionHistory();

        // 3 entries: 1. Creation, 2. Deposit, 3. Withdrawal
        assertEquals(3, history.size(), "History should contain 3 transactions.");

        // Check if the deposit entry is present
        assertTrue(history.get(1).contains("Deposited: 75.0"), "History should contain the deposit entry.");

        // Check if the withdrawal entry is present
        assertTrue(history.get(2).contains("Withdrew: 25.0"), "History should contain the withdrawal entry.");
    }
}