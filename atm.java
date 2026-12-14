import java.util.Scanner;
class atm
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int balance = 10000, withdrawal;

        System.out.print("Enter withdrawal amount: ");
        withdrawal = sc.nextInt();

        if (withdrawal <= 0)
        {
            System.out.println("Invalid Withdrawal Amount");
        }
        else if (withdrawal % 100 != 0)
        {
            System.out.println("Withdrawal must be in multiples of 100");
        }
        else if (withdrawal > balance)
        {
            System.out.println("Insufficient Balance");
        }
        else
        {
            balance = balance - withdrawal;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}
