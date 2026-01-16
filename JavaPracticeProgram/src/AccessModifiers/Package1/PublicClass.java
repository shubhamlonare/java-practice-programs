package AccessModifiers.Package1;

//public members are accessible:
//same class
//same package
//different package
//with or without inheritance

public class PublicClass {
    public int a = 10;

    public void show(){
        System.out.println("Public Method");
    }
}
