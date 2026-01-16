package OOPS.Inheritance;

//The compiler provides a default constructor when no constructor is defined, and the JVM initializes instance variables with default values.

public class DefaultConstructor {

    int id;
    String name;
    boolean active;
    public static void main(String[] args) {
        DefaultConstructor dc = new DefaultConstructor();
        System.out.println(dc.id);      // 0
        System.out.println(dc.name);    // null
        System.out.println(dc.active);  // false
    }
}
