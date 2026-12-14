
import java.util.Scanner;

class charFreq
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int visited[] = new int[str.length()];

        for (int i = 0; i < str.length(); i++)
        {
            if (visited[i] == 1)
                continue;

            int count = 1;

            for (int j = i + 1; j < str.length(); j++)
            {
                if (str.charAt(i) == str.charAt(j))
                {
                    count++;
                    visited[j] = 1;
                }
            }

            System.out.println(str.charAt(i) + " = " + count);
        }

        sc.close();
    }
}
