package AccessModifiers.Package1;

public class PrivateClass {
    private int a = 40;

    private void show() {
        System.out.println("Private method");
    }

    public void accessPrivate() {
        // private members accessible inside same class
        System.out.println(a);
        show();
    }
}
