package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArrayList {

    public static void main(String[] args) {
        ArrayList<String> StringList = new ArrayList<>();
        StringList.add("Shubham");
        StringList.add("Achyut");
        StringList.add("Vaibhav");
        StringList.add("Bharat");
        StringList.add("Narsinh");

        System.out.println("Normal Array: " + StringList);
//        Collections.reverse(StringList);

        ArrayList<String> manualReverse = new ArrayList<>();
        for(int i = StringList.size() - 1; i >= 0; i--){
            manualReverse.add(StringList.get(i));
        }
//        System.out.println("Reversed Array: " + StringList);
        System.out.println("Manual Reversed Array: " + manualReverse);

    }
}
