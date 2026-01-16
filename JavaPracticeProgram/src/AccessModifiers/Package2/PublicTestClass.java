package AccessModifiers.Package2;

import AccessModifiers.Package1.PublicClass;

public class PublicTestClass {
    public static void main(String[] args) {

        PublicClass pc = new PublicClass();

        System.out.println(pc.a);
        pc.show();

    }
}
