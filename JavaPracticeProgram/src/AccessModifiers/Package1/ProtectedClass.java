package AccessModifiers.Package1;

//protected members are accessible:
//Same class
//Same package
//Subclass in different package
//NOT accessible in non-subclass different package

public class ProtectedClass {

    protected int a = 10;

    protected void show(){
        System.out.println("Protected show");
    }

}
