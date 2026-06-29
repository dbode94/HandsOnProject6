import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/*
Unit 3 Project 3: Employee (Starter with TODOs)
Create an Employee class with name, salary, hireDate; compute years of service.
*/

public class Employee {
    // TODO 1: attributes: name, salary, hireDate
    private String name;
    private double salary;
    private LocalDate hireDate;

    // TODO 2: constructor Employee(String name, double salary, LocalDate hireDate)
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // TODO 3: getYearsOfService() -> int
    public int getYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    // TODO 4: toString()
    public String toString() {
        return "Employee name: " + name +
                "\nSalary: $" + salary +
                "\nHire date: " + hireDate;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // TODO 5: Prompt for name, salary, hire date (YYYY-MM-DD)
        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter hire date (YYYY-MM-DD): ");
        String dateText = input.next();

        LocalDate hireDate = LocalDate.parse(dateText.replace("/", "-"));

        // TODO 6: Create Employee object
        Employee employee = new Employee(name, salary, hireDate);

        // TODO 7: Print employee and years of service
        System.out.println(employee);
        System.out.println("Years of service: " + employee.getYearsOfService());

        input.close();
    }
}