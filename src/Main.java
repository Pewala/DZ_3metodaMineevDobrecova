public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    // 1
    public static void task1() {
        System.out.println("ЗАДАНИЕ 1");
        int[] numbers = {1, 2, 3, 6, 7, 8, 9, 10};

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        System.out.println("Сумма элементов: " + sum);
        System.out.println();
    }

    // 2
    public static void task2() {
        System.out.println("ЗАДАНИЕ 2");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Максимальное число: " + max);
        System.out.println();
    }

    // 3
    public static void task3() {
        System.out.println("ЗАДАНИЕ 3");

        BankAccount account = new BankAccount();
        Person person = new Person("Анастасия", account);

        person.getAccount().deposit(800);
        person.getAccount().withdraw(200);

        System.out.println("Текущий баланс: " + person.getAccount().getBalance());
    }
}

// банковский счет
class BankAccount {
    double balance;

    public BankAccount() {
        balance = 0;
    }

    // положить
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Положил: " + amount);
    }

    // снять
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Снял: " + amount);
        } else {
            System.out.println("Недостаточно средств");
        }
    }

    // посмотреть баланс
    public double getBalance() {
        return balance;
    }
}

class Person {
    private String name;
    private BankAccount account;

    // конструктор
    public Person(String name, BankAccount account) {
        this.name = name;
        this.account = account;
        System.out.println("Имя: " + name);
    }

    // вернуть имя
    public String getName() {
        return name;
    }

    // вернуть банковский счет
    public BankAccount getAccount() {
        return account;
    }
}