package Collections.ArrayList;

import java.util.ArrayList;

public class CloneArrayList {
    public static void main(String[] args) {
        ArrayList<String> arr1 = new ArrayList<>();
        arr1.add("a");
        arr1.add("b");
        arr1.add("c");
        arr1.add("d");

        ArrayList<String> arr2 = new ArrayList<>(arr1);
        System.out.println("Copy of arr1: " + arr2);

        ArrayList<String> arr3 = new ArrayList<>();
        arr3.addAll(arr2);
        System.out.println("Copy of arr2: " + arr3);

        ArrayList<String> arr4 =   (ArrayList<String>) arr1.clone();
        System.out.println("Copy of arr1 : " + arr4);
    }
}
