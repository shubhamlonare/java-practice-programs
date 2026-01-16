package AccessModifiers.Package2;

import AccessModifiers.Package1.DefaultClass;

public class DefaultOtherPackage {
    public static void main(String[] args) {
        DefaultClass obj = new DefaultClass(); //not accessible Default even with inheritance same error
        System.out.println(obj);
    }
}
