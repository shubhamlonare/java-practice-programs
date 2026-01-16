package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
//ArrayList i a resixable array in java. It can grow or shrink dynamically.
public class MainApp1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(1);
        list.add(6);
        list.add(4);
        list.add(4,4);

//        list.set(1,11); // (index which we have to replace, no to be updated)

//        list.add(4,10);

//        list.remove(2);

//        System.out.println(list.get(3));
//        System.out.println(list.contains(4));
//        System.out.println(list.size());
//
//        for(int i = 0; i < list.size(); i++){
//            System.out.println(list.get(i));
//        }

//        for(int x: list){
//            System.out.println(x);
//        }

//        System.out.print(list); shows direct list

        {/* iterators element one by one */}
//        Iterator itr =  list.iterator();
//        while(itr.hasNext()){
//            System.out.println(itr.next());
//        }


        ListIterator litr =list.listIterator();
        while(litr.hasNext()){
            System.out.println(litr.next());
        }
    }
}
