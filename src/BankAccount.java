package src;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.Objects;

public class BankAccount {
    private String ownerName;
    private int balance;
    private LocalDateTime openingDate;
    private boolean isBlocked;
    private String number;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlocked = false;
        this.number = generateAccountNumber();
    }

    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма пополнения должна быть положительной");
            return false;
        }

        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован");
            return false;
        }

        balance += amount;
        System.out.println("Счет пополнен на " + amount + ". Текущий баланс: " + balance);
        return true;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма снятия должна быть положительной");
            return false;
        }

        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован");
            return false;
        }

        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств. Доступно: " + balance);
            return false;
        }

        balance -= amount;
        System.out.println("Снято " + amount + ". Текущий баланс: " + balance);
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (otherAccount == null) {
            System.out.println("Ошибка: счет получателя не существует");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Ошибка: сумма перевода должна быть положительной");
            return false;
        }

        if (isBlocked || otherAccount.isBlocked) {
            System.out.println("Ошибка: один из счетов заблокирован");
            return false;
        }

        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств для перевода. Доступно: " + balance);
            return false;
        }

        balance -= amount;
        otherAccount.balance += amount;

        System.out.println("Перевод " + amount + " на счет " + otherAccount.getNumber() +
                " выполнен. Ваш баланс: " + balance);
        return true;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "владелец='" + ownerName + '\'' +
                ", баланс=" + balance +
                ", дата открытия=" + openingDate +
                ", заблокирован=" + isBlocked +
                ", номер счета='" + number + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        BankAccount that = (BankAccount) obj;
        return balance == that.balance &&
                isBlocked == that.isBlocked &&
                Objects.equals(ownerName, that.ownerName) &&
                Objects.equals(openingDate, that.openingDate) &&
                Objects.equals(number, that.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ownerName, balance, openingDate, isBlocked, number);
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public String getNumber() {
        return number;
    }
}