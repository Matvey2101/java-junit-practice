package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

public class BankAccountTest {

    private BankAccount bankAccount;

    @BeforeEach
    void setUp() {
        bankAccount = new BankAccount(1000);
    }

    @Test
    void testDeposit() {
        int expected = 1500;
        bankAccount.deposit(500);
        int actual = bankAccount.getBalance();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testWithdraw() {
        int expected = 700;
        bankAccount.withdraw(300);
        int actual = bankAccount.getBalance();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testWithdrawWithInsufficientFunds() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> bankAccount.withdraw(1500)
        );
        int expected = 1000;
        Assertions.assertEquals(expected, bankAccount.getBalance());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100, -1000})
    void testDepositWithInvalidAmount(int amount) {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> bankAccount.deposit(amount)
        );
        int expected = 1000;
        Assertions.assertEquals(expected, bankAccount.getBalance());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 999",
            "999, 1",
            "1000, 0"
    })
    void testWithdrawWithValidAmount(int amount, int expected) {
        bankAccount.withdraw(amount);
        int actual = bankAccount.getBalance();
        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "-1, 1000",
            "0, 1000",
            "1001, 1000"
    })
    void testWithdrawWithInvalidAmount(int amount, int expected) {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> bankAccount.withdraw(amount)
        );
        Assertions.assertEquals(expected, bankAccount.getBalance());
    }

    @Test
    void testMultipleTransactions() {
        int expected = 1500;
        bankAccount.deposit(500);
        Assertions.assertEquals(expected, bankAccount.getBalance());

        expected = 1300;
        bankAccount.withdraw(200);
        Assertions.assertEquals(expected, bankAccount.getBalance());

        expected = 1400;
        bankAccount.deposit(100);
        Assertions.assertEquals(expected, bankAccount.getBalance());

        expected = 1000;
        bankAccount.withdraw(400);
        Assertions.assertEquals(expected, bankAccount.getBalance());

    }

    private static Stream<Arguments> depositTestData() {
        return Stream.of(
                Arguments.of(1, 1001),
                Arguments.of(500, 1500),
                Arguments.of(1000, 2000),
                Arguments.of(5000, 6000)

        );

    }

    @ParameterizedTest
    @MethodSource("depositTestData")
    public void testDepositWithValidAmount(int amount, int expected) {
        bankAccount.deposit(amount);
        int actual = bankAccount.getBalance();
        Assertions.assertEquals(expected, actual);
    }


    private static Stream<Arguments> withdrawTestData() {
        return Stream.of(
                Arguments.of(new BankAccount(500), 100, 400),
                Arguments.of(new BankAccount(1000), 1000, 0),
                Arguments.of(new BankAccount(5000), 2500, 2500),
                Arguments.of(new BankAccount(1), 1, 0)
        );
    }

    @ParameterizedTest
    @MethodSource("withdrawTestData")
    public void testWithdrawTestData(BankAccount account, int amount, int expected) {
        account.withdraw(amount);
        Assertions.assertEquals(expected, account.getBalance());
    }


    private static Stream<Arguments> testWithdrawWithInvalidAmountAndDifferentBalances() {
        return Stream.of(
                Arguments.of(new BankAccount(500), 501, 500),
                Arguments.of(new BankAccount(1000), -100, 1000),
                Arguments.of(new BankAccount(0), 1, 0),
                Arguments.of(new BankAccount(5000), 0, 5000)
        );
    }

    @ParameterizedTest
    @MethodSource("testWithdrawWithInvalidAmountAndDifferentBalances")
    public void testWithdrawWithInvalidAmountAndDifferentBalances(BankAccount account, int amount, int expected) {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(amount)
        );
        Assertions.assertEquals(expected, account.getBalance());
    }

}
