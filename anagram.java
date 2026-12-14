
import java.util.Scanner;

class anagram
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        s1 = s1.replace(" ", "").toLowerCase();
        s2 = s2.replace(" ", "").toLowerCase();

        if (s1.length() != s2.length())
        {
            System.out.println("Both strings are not Anagrams");
        }
        else
        {
            int count = 0;

            for (int i = 0; i < s1.length(); i++)
            {
                char ch = s1.charAt(i);

                for (int j = 0; j < s2.length(); j++)
                {
                    if (ch == s2.charAt(j))
                    {
                        count++;
                        s2 = s2.substring(0, j) + "#" +
                             s2.substring(j + 1);
                        break;
                    }
                }
            }

            if (count == s1.length())
                System.out.println("Both strings are Anagrams");
            else
                System.out.println("Both strings are not Anagrams");
        }

        sc.close();
    }
}
