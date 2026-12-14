
import java.util.Scanner;

class reverseWords
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String words[] = str.split(" ");

        System.out.println("Reversed sentence:");

        for (int i = words.length - 1; i >= 0; i--)
        {
            System.out.print(words[i] + " ");
        }

        sc.close();
    }
}
