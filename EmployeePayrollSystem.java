import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Employee implements Serializable {
    private int id;
    private String name;
    private double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateSalary() {
        double hra = basicSalary * 0.20;  // 20%
        double da  = basicSalary * 0.10;  // 10%
        double pf  = basicSalary * 0.05;  // 5%
        return (basicSalary + hra + da - pf);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name +
                ", Basic Salary: " + basicSalary +
                ", Net Salary: " + calculateSalary();
    }
}

public class PayrollSystem {
    private static final String FILE_NAME = "employees.dat";
    private ArrayList<Employee> employees;
    Scanner sc = new Scanner(System.in);

    public PayrollSystem() {
        employees = loadEmployees();
    }

    private ArrayList<Employee> loadEmployees() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));
            return (ArrayList<Employee>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void saveEmployees() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(employees);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        employees.add(new Employee(id, name, salary));
        saveEmployees();
        System.out.println("Employee Added Successfully!");
    }

    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println(e);
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    public void menu() {
        while (true) {
            System.out.println("\n--- EMPLOYEE PAYROLL SYSTEM ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: 
                    System.out.println("Exiting...");
                    return;
                default: 
                    System.out.println("Invalid Option!");
            }
        }
    }

    public static void main(String[] args) {
        PayrollSystem ps = new PayrollSystem();
        ps.menu();
    }
}
