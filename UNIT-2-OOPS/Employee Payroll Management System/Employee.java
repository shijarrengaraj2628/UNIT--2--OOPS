import java.util.Scanner;

interface Payroll {
    void calculateSalary();
    void displayDetails();
}

interface Person {
    String getName();
    String getID();
}

class Employee implements Payroll, Person {
    private String name;
    private String employeeID;
    private double basicSalary;
    private double hra;
    private double bonus;
    private double totalSalary;

    Employee(String name, String employeeID, double basicSalary, double hra, double bonus) {
        this.name = name;
        this.employeeID = employeeID;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.bonus = bonus;
    }

    public String getName() {
        return name;
    }

    public String getID() {
        return employeeID;
    }

    public void calculateSalary() {
        totalSalary = basicSalary + hra + bonus;
    }

    public void displayDetails() {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID   : " + employeeID);
        System.out.println("Total Salary  : " + totalSalary);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter HRA: ");
        double hra = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        Employee emp = new Employee(name, id, basic, hra, bonus);

        emp.calculateSalary();

        System.out.println("Employee Payroll Details");
        emp.displayDetails();

        sc.close();
    }
}