
class Book
{
    String title, author;
    int bookId;
    boolean available = true;

    void issueBook()
    {
        if (available == true)
        {
            available = false;
            System.out.println("Book Issued Successfully");
        }
        else
        {
            System.out.println("Book is Already Issued");
        }
    }

    void returnBook()
    {
        if (available == false)
        {
            available = true;
            System.out.println("Book Returned Successfully");
        }
        else
        {
            System.out.println("Book is Already Available");
        }
    }

    void display()
    {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Book ID: " + bookId);

        if (available == true)
            System.out.println("Availability: Yes");
        else
            System.out.println("Availability: No");
    }

    public static void main(String[] args)
    {
        Book b = new Book();

        b.title = "Java Programming";
        b.author = "James Gosling";
        b.bookId = 101;

        b.issueBook();
        b.returnBook();

        System.out.println();
        b.display();
    }
}
