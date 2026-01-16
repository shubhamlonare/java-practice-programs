package Practice;

public class MainApp4 {

    void m1(int no1){
        System.out.println("number 1: " + no1);
    }

    void m1(String no1){
        System.out.println("result: " + (no1));
    }

    public static void main(String[] args) {
        MainApp4 m = new MainApp4();

        m.m1(2);
        m.m1("Shubham");
    }

}
