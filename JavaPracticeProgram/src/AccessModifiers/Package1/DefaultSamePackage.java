package AccessModifiers.Package1;

public class DefaultSamePackage {
    public static void main(String[] args) {

        DefaultClass obj = new DefaultClass();

        System.out.println(obj.a); // allowed
        obj.show();                // allowed
    }
}
