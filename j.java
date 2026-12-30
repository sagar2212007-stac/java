// ===================== #1 ATM.java (Question 1) =====================
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000;
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    if (w <= 0)
                        System.out.println("Invalid amount!");
                    else if (w > balance)
                        System.out.println("Insufficient balance!");
                    else {
                        balance -= w;
                        System.out.println("Please collect your cash: " + w);
                    }
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    if (d <= 0)
                        System.out.println("Invalid amount!");
                    else {
                        balance += d;
                        System.out.println("Deposited successfully: " + d);
                    }
                    break;
                case 3:
                    System.out.println("Current balance: " + balance);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}


// ===================== #2 EmployeeCLA.java (Question 2) =====================
public class EmployeeCLA {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java EmployeeCLA <name> <age> <department>");
            return;
        }

        String name = args[0];
        String department = args[2];
        int age;

        try {
            age = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a number.");
            return;
        }

        if (age <= 18) {
            System.out.println("Error: Age must be greater than 18.");
            return;
        }

        System.out.println("--- Employee Details ---");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
    }
}


// ===================== #3 StudentDemo.java (Question 3) =====================
class Student {
    private int id;
    private String name;
    private int marks;

    private static int count = 0;

    Student() {
        this(0, "Unknown", 0);
    }

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        count++;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public static int getCount() { return count; }

    public static Student addBonus(Student s, int bonus) {
        return new Student(s.id, s.name, s.marks + bonus);
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(101, "Asha", 78);

        s1.setId(100);
        s1.setName("Ravi");
        s1.setMarks(65);

        System.out.println("Before bonus:");
        s1.display();
        s2.display();

        Student s3 = Student.addBonus(s2, 10);
        System.out.println("\nAfter adding 10 bonus marks to Asha:");
        s3.display();

        System.out.println("\nTotal students created: " + Student.getCount());
    }
}


// ===================== #4 ShapeDemo.java (Question 6) =====================
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius;
    Circle(double radius) { this.radius = radius; }

    @Override
    double area() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() { return length * width; }
}

class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() { return 0.5 * base * height; }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s;

        s = new Circle(5);
        System.out.println("Area of Circle    : " + s.area());

        s = new Rectangle(4, 6);
        System.out.println("Area of Rectangle : " + s.area());

        s = new Triangle(10, 5);
        System.out.println("Area of Triangle  : " + s.area());
    }
}


// ===================== #5 employee.java (Module 3 - Program 1) =====================
import java.io.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID=" + id + "Name=" + name + "Salary=" + salary;
    }
}

class manager extends Employee {
    String dept;

    manager(int id, String name, double salary, String dept) {
        super(id, name, salary);
        this.dept = dept;
    }

    public String toString() {
        return "ID=" + id + "Name=" + name + "Salary=" + salary + "department=" + dept;
    }
}

public class employee {
    public static void main(String[] args) {
        File file = new File("employee4.txt");
        try {
            if (file.createNewFile())
                System.out.println("New file is created");
            else
                System.out.println("File is already created");

            manager m = new manager(101, "A", 2000, "CSE");
            Employee e1 = new Employee(102, "B", 1000);

            try (FileOutputStream out = new FileOutputStream(file)) {
                out.write((m + "\n" + e1).toString().getBytes());
            }
            try (FileInputStream in = new FileInputStream(file)) {
                System.out.println(new String(in.readAllBytes()));
            }
        } catch (IOException e) {
            System.out.println("Exception");
        }
    }
}


// ===================== #6 TestResultDemo.java (Module 3 - Program 2) =====================
import java.io.*;

abstract class Test {
    double marks;

    Test(double marks) {
        this.marks = marks;
    }

    abstract void generateResult();

    String grade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }
}

class OnlineTest extends Test {
    OnlineTest(double marks) {
        super(marks);
    }

    @Override
    void generateResult() {
        System.out.println("Online Test: Marks = " + marks
                + ", Grade = " + grade());
    }
}

class OfflineTest extends Test {
    OfflineTest(double marks) {
        super(marks);
    }

    @Override
    final void generateResult() {
        System.out.println("Offline Test: Marks = " + marks
                + ", Grade = " + grade());
    }
}

public class TestResultDemo {
    public static void main(String[] args) {
        File file = new File("marks.txt");
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("78.5\n");
                writer.write("91\n");
            } catch (IOException e) {
                System.out.println("Unable to create marks file.");
                return;
            }
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                double marks = Double.parseDouble(line.trim());
                Test test;
                if (count % 2 == 0)
                    test = new OnlineTest(marks);
                else
                    test = new OfflineTest(marks);
                test.generateResult();
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error reading marks: " + e.getMessage());
        }
    }
}


// ===================== #7 Person / Staff Details (Module 4 - Program 1) =====================
// ----- File 1: university/staff/Professor.java -----
package university.staff;

interface PersonDetails {
    void display();
}

interface StaffDetails extends PersonDetails {
    double calculateSalary() throws Exception;
}

public class Professor implements StaffDetails {
    private String name;
    private double salary;

    public Professor(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Professor: " + name);
    }

    public double calculateSalary() throws Exception {
        if (name == null)
            throw new Exception("Name cannot be null");
        if (salary < 0)
            throw new Exception("Salary cannot be negative");
        return salary;
    }
}

// ----- File 2: StaffDemo.java -----
import university.staff.Professor;

public class StaffDemo {
    public static void main(String[] args) {
        Professor[] list = {
            new Professor("Dr. Rao", 75000),
            new Professor(null, 50000),
            new Professor("Dr. Devi", -100)
        };
        for (Professor p : list) {
            try {
                p.display();
                System.out.println("Salary: " + p.calculateSalary());
            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}


// ===================== #8 Student Registration (Module 4 - Program 2) =====================
// ----- File 1: student/registration/InvalidRegistrationException.java -----
package student.registration;

public class InvalidRegistrationException extends Exception {
    public InvalidRegistrationException(String message) {
        super(message);
    }
}

// ----- File 2: student/registration/Student.java -----
package student.registration;

interface Registrable {
    void register() throws InvalidRegistrationException;
}

public class Student implements Registrable {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void register() throws InvalidRegistrationException {
        if (age < 18)
            throw new InvalidRegistrationException(name + ": age must be 18 or above");
        System.out.println(name + " registered successfully");
    }
}

// ----- File 3: RegistrationDemo.java -----
import student.registration.*;

public class RegistrationDemo {
    public static void main(String[] args) {
        Student[] list = { new Student("Anita", 20), new Student("Rahul", 17) };
        for (Student s : list) {
            try {
                s.register();
            } catch (InvalidRegistrationException e) {
                System.out.println("Custom Exception: " + e.getMessage());
            } finally {
                System.out.println("Registration closed");
            }
        }
    }
}


// ===================== #9 TicketCounterDemo.java (Module 5 - Program 1) =====================
class TicketCounter {
    private int availableTickets = 5;

    public synchronized void bookTicket(String user) {
        System.out.println(user + " is trying to book a ticket.");
        if (availableTickets > 0) {
            System.out.println(user + " booked ticket " + availableTickets);
            availableTickets--;
            System.out.println("Tickets remaining: " + availableTickets);
        } else {
            System.out.println(user + " could not book: no tickets available.");
        }
    }
}

class VIPUser extends Thread {
    private TicketCounter counter;

    VIPUser(TicketCounter counter) {
        super("VIP-User");
        this.counter = counter;
        setPriority(Thread.MAX_PRIORITY);
    }

    @Override
    public void run() {
        counter.bookTicket(getName());
    }
}

class RegularUser implements Runnable {
    private TicketCounter counter;
    private String userName;

    RegularUser(TicketCounter counter, String userName) {
        this.counter = counter;
        this.userName = userName;
    }

    @Override
    public void run() {
        counter.bookTicket(userName);
    }
}

public class TicketCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        TicketCounter counter = new TicketCounter();
        VIPUser vip = new VIPUser(counter);
        Thread regular1 = new Thread(new RegularUser(counter, "Regular-User-1"));
        Thread regular2 = new Thread(new RegularUser(counter, "Regular-User-2"));
        Thread regular3 = new Thread(new RegularUser(counter, "Regular-User-3"));
        Thread regular4 = new Thread(new RegularUser(counter, "Regular-User-4"));

        regular1.setPriority(Thread.NORM_PRIORITY);
        regular2.setPriority(Thread.NORM_PRIORITY);
        regular3.setPriority(Thread.NORM_PRIORITY);
        regular4.setPriority(Thread.NORM_PRIORITY);

        vip.start();
        regular1.start();
        regular2.start();
        regular3.start();
        regular4.start();

        vip.join();
        regular1.join();
        regular2.join();
        regular3.join();
        regular4.join();

        System.out.println("\nAll booking threads completed.");
    }
}


// ===================== #10 BankApp.java (Module 5 - Program 2) =====================
public class BankApp {
    enum TransactionType { DEPOSIT, WITHDRAW }

    static double balance = 1000;

    static synchronized void deposit(double amount) {
        print("depositing", amount);
        balance += amount;
        System.out.println("Updated Balance: $" + balance);
    }

    static synchronized void withdraw(double amount) {
        print("withdrawing", amount);
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Updated Balance: $" + balance);
        } else {
            System.out.println("Insufficient funds for " + Thread.currentThread().getName());
        }
    }

    static synchronized double getBalance() {
        return balance;
    }

    static void print(String action, double amount) {
        Thread t = Thread.currentThread();
        System.out.println(t.getName() + " [Priority: " + t.getPriority() + "] is " + action
                + ": $" + amount);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Demonstrating Enum Methods ---");
        System.out.print("Available Types (values()): ");
        for (TransactionType type : TransactionType.values()) {
            System.out.print(type + " ");
        }
        System.out.println();
        System.out.println("Converted String to Enum (valueOf()): "
                + TransactionType.valueOf("DEPOSIT") + "\n");
        System.out.println("Account 1001 created with balance: $" + getBalance() + "\n");
        System.out.println("--- Starting Concurrent Transactions ---");

        Thread t1 = new Thread(() -> deposit(500), "DepositThread-High");
        Thread t2 = new Thread(() -> withdraw(300), "WithdrawThread-Low");
        Thread t3 = new Thread(() -> deposit(200), "DepositThread-Normal");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);

        t2.start();
        t3.start();
        t1.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nFinal Balance: $" + getBalance());
    }
}
