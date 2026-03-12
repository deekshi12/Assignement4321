package assignment;

class BankAccount {
    private int balance = 1000;

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }

    void display() {
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.deposit(500);
        b.withdraw(200);
        b.display();
    }
}


