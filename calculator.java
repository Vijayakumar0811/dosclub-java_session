
import java.util.Scanner;

class calculator
{
    static int add(int a, int b)
    {
        return a + b;
    }

    static int subtract(int a, int b)
    {
        return a - b;
    }

    static int multiply(int a, int b)
    {
        return a * b;
    }

    static void divide(int a, int b)
    {
        if (b == 0)
            System.out.println("Division: Cannot divide by zero");
        else
            System.out.println("Division: " + (a / b));
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.print("Enter A: ");
        a = sc.nextInt();

        System.out.print("Enter B: ");
        b = sc.nextInt();

        System.out.println("Addition: " + add(a, b));
        System.out.println("Subtraction: " + subtract(a, b));
        System.out.println("Multiplication: " + multiply(a, b));

        divide(a, b);

        sc.close();
    }
}
