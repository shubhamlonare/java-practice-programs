package Loops;

import java.util.ArrayList;

public class ForEach {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();

        list.add(1);
        list.add("xyz");
        list.add("pune");
        list.add(true);

        list.forEach(i -> System.out.print(i));

    }
}
