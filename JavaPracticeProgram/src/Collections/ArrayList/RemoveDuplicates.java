package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Integer> UniqueNumbers = new ArrayList<>();

//        Integer number[] = {2,4,2,5,7,56,23,1,4,3,1,3};

//        numbers.addAll(Arrays.asList(number));
        numbers.add(40);
        numbers.add(20);
        numbers.add(40);
        numbers.add(40);
        numbers.add(50);
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        for(int x : numbers){
            if(!UniqueNumbers.contains(x)){
                UniqueNumbers.add(x);
            }
        }

        System.out.println("Not unique: " + numbers);
        System.out.println("Unique Numbers: " + UniqueNumbers);

    }
}
