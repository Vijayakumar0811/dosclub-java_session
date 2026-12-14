
import java.util.Scanner;

class Rectangle
{
    int length, breadth;

    int calculateArea()
    {
        return length * breadth;
    }

    int calculatePerimeter()
    {
        return 2 * (length + breadth);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Rectangle r = new Rectangle();

        System.out.print("Enter length: ");
        r.length = sc.nextInt();

        System.out.print("Enter breadth: ");
        r.breadth = sc.nextInt();

        System.out.println("Area: " + r.calculateArea());
        System.out.println("Perimeter: " + r.calculatePerimeter());

        sc.close();
    }
}
