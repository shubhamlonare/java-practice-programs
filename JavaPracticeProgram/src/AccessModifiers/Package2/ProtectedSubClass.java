package AccessModifiers.Package2;

import AccessModifiers.Package1.ProtectedClass;

public class ProtectedSubClass extends ProtectedClass {

    public static void main(String[] args) {
        ProtectedSubClass psc = new ProtectedSubClass();

        System.out.println(psc.a);
        psc.show();

        // by creating object not possible
//        ProtectedClass obj = new ProtectedClass();
//        System.out.println(obj.a);  //ERROR in different package
    }

}
