
class Product
{
    String name;
    int id, quantity;
    double price;

    void display()
    {
        System.out.println("Product Name: " + name);
        System.out.println("Product ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Product Value: " + (price * quantity));
        System.out.println();
    }

    public static void main(String[] args)
    {
        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();

        p1.name = "Pen";
        p1.id = 101;
        p1.price = 10;
        p1.quantity = 5;

        p2.name = "Book";
        p2.id = 102;
        p2.price = 50;
        p2.quantity = 3;

        p3.name = "Pencil";
        p3.id = 103;
        p3.price = 5;
        p3.quantity = 10;

        System.out.println("Product 1 Details:");
        p1.display();

        System.out.println("Product 2 Details:");
        p2.display();

        System.out.println("Product 3 Details:");
        p3.display();
    }
}
