
class Car
{
    String brand, model;
    double price;

    void display()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args)
    {
        Car c1 = new Car();
        Car c2 = new Car();
        Car c3 = new Car();

        c1.brand = "Toyota";
        c1.model = "Innova";
        c1.price = 2000000;

        c2.brand = "Hyundai";
        c2.model = "Creta";
        c2.price = 1500000;

        c3.brand = "BMW";
        c3.model = "X5";
        c3.price = 7500000;

        System.out.println("Car 1 Details:");
        c1.display();

        System.out.println("Car 2 Details:");
        c2.display();

        System.out.println("Car 3 Details:");
        c3.display();

        Car highest = c1;

        if (c2.price > highest.price)
            highest = c2;

        if (c3.price > highest.price)
            highest = c3;

        System.out.println("Highest Priced Car:");
        highest.display();
    }
}

