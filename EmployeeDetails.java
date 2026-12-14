
import java.util.Scanner;

class EmployeeDetails
{
    String name;
    private double salary;

    public void setSalary(double s)
    {
        if (s > 0)
        {
            salary = s;
        }
        else
        {
            System.out.println("Invalid Salary");
        }
    }

    public void display()
    {
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        EmployeeDetails e = new EmployeeDetails();

        System.out.print("Enter employee name: ");
        e.name = sc.nextLine();

        System.out.print("Enter salary: ");
        double s = sc.nextDouble();

        e.setSalary(s);
        e.display();

        sc.close();
    }
}
