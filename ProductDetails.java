
import java.util.Scanner;

class ProductDetails
{
    String name;
    private double price;

    public void setPrice(double p)
    {
        if (p > 0)
        {
            price = p;
        }
        else
        {
            System.out.println("Invalid Price");
        }
    }

    public void display()
    {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ProductDetails p = new ProductDetails();

        System.out.print("Enter product name: ");
        p.name = sc.nextLine();

        System.out.print("Enter product price: ");
        double amount = sc.nextDouble();

        p.setPrice(amount);
        p.display();

        sc.close();
    }
}
