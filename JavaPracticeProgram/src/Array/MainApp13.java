package Array;

//13. Find duplicates in string array
//
//Write a Java program to find duplicate values in an array of string values.

public class MainApp13 {

    public static void main(String[] args) {
        String arr[] = {"abc", "xyz", "abc", "pqr", "pqr", "abc"};

        String duplicateString[] = new String[arr.length];
        int position = 0;

        for(int i = 0; i < arr.length; i++){
            boolean alreadyAdded = false;

            for(int j = 0; j < position; j++){
                if(duplicateString[j].equals(arr[i])){
                    alreadyAdded = true;
                    break;
                }
            }

            if(alreadyAdded) continue;

            for(int j = i+1; j < arr.length; j++){
                if(arr[i].equals(arr[j])){
                    duplicateString[position++] = arr[i];
                    break;
                }
            }
        }

        for(int i = 0; i < position; i++){
            System.out.print(duplicateString[i] + " ");
        }
    }
}
