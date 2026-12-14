import java.util.Scanner;

public class largestNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a, b, c, largest, smallest;

        System.out.print("Enter A: ");
        a = sc.nextInt();

        System.out.print("Enter B: ");
        b = sc.nextInt();

        System.out.print("Enter C: ");
        c = sc.nextInt();

        if (a > b && a > c)
            largest = a;
        else if (b > c)
            largest = b;
        else
            largest = c;

        if (a < b && a < c)
            smallest = a;
        else if (b < c)
            smallest = b;
        else
            smallest = c;

        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);

        sc.close();
    }
}
