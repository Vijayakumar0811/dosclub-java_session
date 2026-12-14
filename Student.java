
class Student
{
    String name;
    private int mark;

    public void setMark(int m)
    {
        if (m >= 0 && m <= 100)
        {
            mark = m;
        }
        else
        {
            System.out.println("Invalid Mark");
        }
    }

    public void display()
    {
        System.out.println("Student Name: " + name);
        System.out.println("Student Mark: " + mark);
    }

    public static void main(String[] args)
    {
        Student s = new Student();

        s.name = "Arun";
        s.setMark(85);

        s.display();
    }
}
