
import java.util.Scanner;

class palindrome
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, temp, digit, reverse = 0;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        temp = n;

        while (temp > 0)
        {
            digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        System.out.println("Reverse: " + reverse);

        if (reverse == n)
            System.out.println("Palindrome: Yes");
        else
            System.out.println("Palindrome: No");

        sc.close();
    }
}
