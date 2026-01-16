package Simple;

public class MainApp4 {
    public static void main(String[] args) {
        int a, b, temp;

        a = 20;
        b = 10;

        temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping " + "a = " +  a +" "+ "b = "+ b);
    }
}
