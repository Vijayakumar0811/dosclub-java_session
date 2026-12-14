
import java.util.Scanner;

class StudentResult
{
    static int calculateTotal(int a, int b, int c, int d, int e)
    {
        return a + b + c + d + e;
    }

    static double calculateAverage(int total)
    {
        return total / 5.0;
    }

    static char calculateGrade(double avg)
    {
        if (avg >= 90)
            return 'A';
        else if (avg >= 80)
            return 'B';
        else if (avg >= 70)
            return 'C';
        else if (avg >= 50)
            return 'D';
        else
            return 'F';
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a, b, c, d, e, total;
        double average;
        char grade;

        System.out.print("Enter five subject marks: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        total = calculateTotal(a, b, c, d, e);
        average = calculateAverage(total);
        grade = calculateGrade(average);

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
