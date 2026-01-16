package AccessModifiers.Package2;

import AccessModifiers.Package1.PrivateClass;

public class PrivateTestClass {
    public static void main(String[] args) {
        PrivateClass obj = new PrivateClass();

        // System.out.println(obj.a);  //ERROR
        // obj.show();                 //ERROR

        obj.accessPrivate();          // ✅ allowed via public method
    }
}
