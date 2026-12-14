
import java.util.Scanner;

class MobileBattery
{
    private int battery;

    public void chargeBattery(int b)
    {
        if (b >= 0 && b <= 100)
        {
            battery = b;
        }
        else
        {
            System.out.println("Invalid Battery Percentage");
        }
    }

    public void display()
    {
        System.out.println("Battery Level: " + battery + "%");
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        MobileBattery m = new MobileBattery();

        System.out.print("Enter initial battery: ");
        int initial = sc.nextInt();

        m.chargeBattery(initial);

        System.out.print("Charge to: ");
        int b = sc.nextInt();

        m.chargeBattery(b);

        m.display();

        sc.close();
    }
}
