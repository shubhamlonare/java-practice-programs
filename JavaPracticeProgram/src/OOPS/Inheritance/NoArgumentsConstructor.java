package OOPS.Inheritance;

//A no-argument constructor is a constructor that takes no parameters.
//It is used to create an object with default values.
class Student{
    String name;

    // No-Argument Constructor
    Student()
    {
        name = "Shubham";  // Assigning default value
    }

    void display()
    {
        System.out.println("Student Name: " + name);
    }

}
public class NoArgumentsConstructor {

    public static void main(String[] args) {
        Student std = new Student();
        std.display();
    }
}
