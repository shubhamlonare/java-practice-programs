package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class MinAndMax {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(40);
        numbers.add(20);
        numbers.add(40);
        numbers.add(40);
        numbers.add(50);
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        int min = Collections.min(numbers);
        int max = Collections.max(numbers);

        Integer minManual = numbers.get(0);
        Integer maxManual = numbers.get(0);

        for(int i : numbers){
            if(i < minManual){minManual = i;}
            if(i > maxManual){maxManual = i;}
        }

        System.out.println(minManual + " , " +  maxManual);

    }
}
