
import java.util.Scanner;

class RemoveDuplicates
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, k = 0;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        int a[] = new int[n];
        int b[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++)
        {
            int count = 0;

            for (int j = 0; j < k; j++)
            {
                if (a[i] == b[j])
                {
                    count++;
                    break;
                }
            }

            if (count == 0)
            {
                b[k] = a[i];
                k++;
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < k; i++)
        {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}
