package src;

public class Main {
    public static void main(String[] args) {
        // Создание счетов
        BankAccount account1 = new BankAccount("Иван Петров");
        BankAccount account2 = new BankAccount("Мария Сидорова");

        System.out.println("Созданы счета:");
        System.out.println(account1);
        System.out.println(account2);
        System.out.println();

        // Проверка пополнения
        System.out.println("Пополнение счета");
        account1.deposit(1000);
        account2.deposit(500);
        System.out.println();

        // Проверка снятия
        System.out.println("Снятие со счета");
        account1.withdraw(300);
        account1.withdraw(800); // Неуспешная операция
        System.out.println();

        // Проверка перевода
        System.out.println("Перевод между счетами");
        account1.transfer(account2, 200);
        System.out.println();

        // Проверка блокировки
        System.out.println("Блокировка счета");
        account1.setBlocked(true);
        account1.deposit(100); // Неуспешно
        account1.transfer(account2, 50); // Неуспешно
        System.out.println();

        // Проверка сравнения
        System.out.println("Сравнение счетов");
        BankAccount account3 = new BankAccount("Иван Петров");
        System.out.println("account1 равен account3? " + account1.equals(account3));
        System.out.println("account1 равен самому себе? " + account1.equals(account1));
        System.out.println("account1 равен account2? " + account1.equals(account2));
        System.out.println();

        // Итоговое состояние счетов
        System.out.println("Итоговое состояние счетов");
        System.out.println(account1);
        System.out.println(account2);
    }
}