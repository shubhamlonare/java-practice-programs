package Practice;

class A1{

    void m1(){
        System.out.println("m1 in class A1");
    }

}

class B1 extends A1{
    @Override
    void m1(){
        System.out.println("m1 in class B1");
    }
}


public class MainApp5 {
    public static void main(String[] args) {
        A1 a = new B1();
        a.m1();
    }
}

