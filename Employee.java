
class Employee
{
    String name;
    int id;
    double salary;

    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args)
    {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.name = "Arun";
        e1.id = 101;
        e1.salary = 18000;

        e2.name = "Kumar";
        e2.id = 102;
        e2.salary = 22000;

        e3.name = "Ravi";
        e3.id = 103;
        e3.salary = 25000;

        System.out.println("Employee 1 Details:");
        e1.display();

        System.out.println("Employee 2 Details:");
        e2.display();

        System.out.println("Employee 3 Details:");
        e3.display();
    }
}
