import java.util.Scanner;

public class strongNum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, temp, digit, fact, sum = 0;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        temp = n;

        while (temp > 0)
        {
            digit = temp % 10;
            fact = 1;

            for (int i = 1; i <= digit; i++)
            {
                fact = fact * i;
            }

            sum = sum + fact;
            temp = temp / 10;
        }

        if (sum == n)
            System.out.println(n + " is a Strong Number");
        else
            System.out.println(n + " is Not a Strong Number");

        sc.close();
    }
}
