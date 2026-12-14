
import java.util.Scanner;

class VoterDetails
{
    String name;
    private int age;

    public void setAge(int a)
    {
        if (a >= 0)
        {
            age = a;
        }
        else
        {
            System.out.println("Invalid Age");
        }
    }

    public void checkEligibility()
    {
        if (age >= 18)
        {
            System.out.println("Eligible to Vote: Yes");
        }
        else
        {
            System.out.println("Eligible to Vote: No");
        }
    }

    public void display()
    {
        System.out.println("Voter Name: " + name);
        System.out.println("Age: " + age);
        checkEligibility();
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        VoterDetails v = new VoterDetails();

        System.out.print("Enter voter name: ");
        v.name = sc.nextLine();

        System.out.print("Enter age: ");
        int a = sc.nextInt();

        v.setAge(a);
        v.display();

        sc.close();
    }
}
