package Collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class MainApp2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList();

        try{
            list.add(3);
            list.add(2);
            list.add(3);
            list.add(2,4);
            list.add(0,0);
            System.out.print(list);

             // will get the index value.
            System.out.println("index value of 0 " + list.get(0));

            // update value
            System.out.println("updated the value "+list.set(0, 100));

            //Remove Element----
            // Note : in string we can remove element by giving value or index.
            System.out.println("remove element "+list.remove(3));
            System.out.println(list);

            System.out.println("is empty "+list.isEmpty());
            System.out.println("Contains 4 "+list.contains(4));
            System.out.println("Contains 101 "+ list.contains(101));
            System.out.println("Index of 30 "+ list.indexOf(30));
            System.out.println("Index of 4 "+ list.indexOf(3));
            System.out.println("Size: "+ list.size());
            list.clear();
            System.out.println("After clear: " + list);
            System.out.println("Is Empty Now? " + list.isEmpty());


        }catch (IndexOutOfBoundsException e){
            System.out.print(e);
        }
    }
}
