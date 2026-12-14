import java.util.Scanner;

public class triangleType {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter A: ");
        a = sc.nextInt();

        System.out.print("Enter B: ");
        b = sc.nextInt();

        System.out.print("Enter C: ");
        c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a)
        {
            System.out.println("Valid Triangle");

            if (a == b && b == c)
                System.out.println("Type: Equilateral");
            else if (a == b || b == c || a == c)
                System.out.println("Type: Isosceles");
            else
                System.out.println("Type: Scalene");
        }
        else
        {
            System.out.println("Invalid Triangle");
        }

        sc.close();
    }
}
