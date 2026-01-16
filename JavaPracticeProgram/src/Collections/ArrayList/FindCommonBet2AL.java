package Collections.ArrayList;

import java.util.ArrayList;

public class FindCommonBet2AL {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(20);
        list2.add(30);
        list2.add(50);
        list2.add(60);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        //- Purpose: Removes all elements from the current collection except those that are also contained in the specified collection c.
        //- Effect: After calling retainAll, the collection will only keep the elements that are common to both collections (an intersection).
        // Find common elements
        ArrayList<Integer> common = new ArrayList<>(list1);
        common.retainAll(list2);
        System.out.println("Common elements: " + common);


    }
}
