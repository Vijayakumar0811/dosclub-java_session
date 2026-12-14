import java.util.Scanner;
class ebBill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int units, bill;
        System.out.print("Enter units: ");
        units = sc.nextInt();
        if (units <= 100){
            bill = units * 2;
        }
        else if (units <= 200){
            bill = (100 * 2) + (units - 100) * 3;
        }
        else{
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }
        System.out.println("Electricity Bill: Rs. " + bill);
        sc.close();
    }
}
