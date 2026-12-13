package Management;
import java.util.*;

interface EmployeeInfo  // Interface
{
    void display();
    double getSalary();
}

class Details  // Parent class
{
    String name;

    void getName()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = sc.next();
        sc.close();
    }
}

class Employee extends Details implements EmployeeInfo  // Child class using inheritance
{
    int epyId;
    double salary;

    // Method to take employee details
    void getDetails()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        epyId = sc.nextInt();
        sc.close();

        getName();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }

    public void display()   // Method to display details
    {
        System.out.println("Employee ID: " + epyId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public double getSalary()      // Method to get salary
    {
        return salary;
    }
}

public class Management  // Main class
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        Employee epy[] = new Employee[n];

        for(int i = 0; i < n; i++)    // Taking employee details
        {
            epy[i] = new Employee();

            System.out.println("\nEnter details of Employee " + (i+1));
            epy[i].getDetails();
        }

        double total = 0;

        System.out.println("\n--- Employee Details ---");       // Displaying employee details

        for(int i = 0; i < n; i++)
        {
            epy[i].display();
            total = total + epy[i].getSalary();
            System.out.println();
        }

        double average = total / n;  // Calculating average salary

        System.out.println("Total Salary: " + total);
        System.out.println("Average Salary: " + average);
        
        sc.close();

    }
}