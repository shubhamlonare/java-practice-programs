package Collections.Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class MainApp1 {
    public static void main(String[] args) {
        Set s = new HashSet();
        s.add(100);
        s.add(80);
        s.add(90);
        s.add(10);

//        System.out.println(s);

        Iterator itr = s.iterator();

        while (itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
