import java.util.Scanner;
public class armstrongNum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, temp, digit, count = 0, sum = 0, power;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        temp = n;

        while (temp > 0)
        {
            count++;
            temp = temp / 10;
        }

        temp = n;

        while (temp > 0)
        {
            digit = temp % 10;
            power = 1;

            for (int i = 1; i <= count; i++)
            {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == n)
            System.out.println(n + " is an Armstrong Number");
        else
            System.out.println(n + " is Not an Armstrong Number");

        sc.close();
    }
}
