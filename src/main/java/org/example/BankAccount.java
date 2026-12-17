package org.example;

    public class BankAccount {

        private int balance;

        public BankAccount(int balance) {
            this.balance = balance;
        }

        public int getBalance() {
            return balance;
        }

        public int deposit(int amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException();
            }

            balance += amount;
            return amount;
        }

        public void withdraw(int amount) {
            if (amount <= 0 || amount > balance) {
                throw new IllegalArgumentException();
            }

            balance -= amount;
        }
    }
