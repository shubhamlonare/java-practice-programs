package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class SortArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> Numbers = new ArrayList<>();

        Numbers.add(30);
        Numbers.add(21);
        Numbers.add(3);
        Numbers.add(4);
        Numbers.add(65);
        Numbers.add(2);
        Numbers.add(65);
        Numbers.add(21);

        {/* collection sorting */}
//        Collections.sort(Numbers);
//        Collections.sort(Numbers, Collections.reverseOrder());

        {/* manual sorting */}
        for(int i  = 0; i < Numbers.size(); i++){
            for(int j = i + 1; j < Numbers.size(); j++){
                if(Numbers.get(i) > Numbers.get(j)){
                    int temp = Numbers.get(i);
                    Numbers.set(i, Numbers.get(j));
                    Numbers.set(j, temp);
                }
            }
        }

        System.out.println(Numbers);
    }
}
