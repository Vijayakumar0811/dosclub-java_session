
import java.util.Scanner;

class ArraySorting
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, temp;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++)
        {
            for (int j = i + 1; j < n; j++)
            {
                if (a[i] > a[j])
                {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
