
import java.util.Scanner;

class LargestSecondLargest
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++)
        {
            if (a[i] > largest)
            {
                second = largest;
                largest = a[i];
            }
            else if (a[i] > second && a[i] != largest)
            {
                second = a[i];
            }
        }

        System.out.println("Largest: " + largest);
        System.out.println("Second Largest: " + second);

        sc.close();
    }
}
