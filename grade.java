import java.util.Scanner;

public class grade {
     public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int m1, m2, m3, m4, m5, total;
        double average;
        char grade;
        String result;

        System.out.print("Enter Maths mark: ");
        m1 = sc.nextInt();

        System.out.print("Enter Science mark: ");
        m2 = sc.nextInt();

        System.out.print("Enter English mark: ");
        m3 = sc.nextInt();

        System.out.print("Enter Computer mark: ");
        m4 = sc.nextInt();

        System.out.print("Enter Tamil mark: ");
        m5 = sc.nextInt();

        total = m1 + m2 + m3 + m4 + m5;
        average = total / 5.0;

        if (m1 < 35 || m2 < 35 || m3 < 35 || m4 < 35 || m5 < 35){
            grade = 'F';
            result = "Fail";
        }
        else{
            result = "Pass";

            if (average >= 90)
                grade = 'A';
            else if (average >= 80)
                grade = 'B';
            else if (average >= 70)
                grade = 'C';
            else if (average >= 50)
                grade = 'D';
            else
                grade = 'F';
        }
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);

        sc.close();
    }
}
