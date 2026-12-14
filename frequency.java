
import java.util.Scanner;

class frequency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        int a[] = new int[n];
        int visited[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++)
        {
            if (visited[i] == 1)
                continue;

            int count = 1;

            for (int j = i + 1; j < n; j++)
            {
                if (a[i] == a[j])
                {
                    count++;
                    visited[j] = 1;
                }
            }

            System.out.println(a[i] + " -> " + count + " times");
        }

        sc.close();
    }
}
