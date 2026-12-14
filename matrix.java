
import java.util.Scanner;

class matrix
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        int sum[][] = new int[2][2];
        int product[][] = new int[2][2];

        System.out.println("Enter first matrix:");

        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter second matrix:");

        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }

        // Matrix Addition
        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        // Matrix Multiplication
        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                product[i][j] = 0;

                for (int k = 0; k < 2; k++)
                {
                    product[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        System.out.println("Addition:");

        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Multiplication:");

        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 2; j++)
            {
                System.out.print(product[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
