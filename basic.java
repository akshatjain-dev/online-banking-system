import java.util.*;

class Account {
    String accNo, name, password;
    double balance;

    Account(String accNo, String name, String password) {
        this.accNo = accNo;
        this.name = name;
        this.password = password;
        this.balance = 0.0;
    }

    boolean login(String pass) {
        return password.equals(pass);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited. Balance: ₹" + balance);
        } else System.out.println("Invalid amount!");
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn. Balance: ₹" + balance);
        } else System.out.println("Insufficient balance!");
    }

    void display() {
        System.out.println("\n--- Account Info ---");
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: ₹" + balance);
    }
}

public class OnlineBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Account> accounts = new HashMap<>();
        Account current = null;
        int count = 1000;

        while (true) {
            System.out.println("\n===== ONLINE BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. View Info");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();
                    System.out.print("Set Password: ");
                    String p = sc.nextLine();
                    String id = "AC" + (++count);
                    accounts.put(id, new Account(id, n, p));
                    System.out.println("Account Created! Account No: " + id);
                }
                case 2 -> {
                    System.out.print("Enter Account No: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String p = sc.nextLine();
                    Account a = accounts.get(id);
                    if (a != null && a.login(p)) {
                        current = a;
                        System.out.println("Login Successful! Welcome " + a.name);
                    } else System.out.println("Invalid credentials!");
                }
                case 3 -> {
                    if (current != null) {
                        System.out.print("Enter amount: ");
                        current.deposit(sc.nextDouble());
                    } else System.out.println("Login first!");
                }
                case 4 -> {
                    if (current != null) {
                        System.out.print("Enter amount: ");
                        current.withdraw(sc.nextDouble());
                    } else System.out.println("Login first!");
                }
                case 5 -> {
                    if (current != null) current.display();
                    else System.out.println("Login first!");
                }
                case 6 -> {
                    current = null;
                    System.out.println("Logged out!");
                }
                case 7 -> {
                    System.out.println("Thank you for using Online Banking!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

