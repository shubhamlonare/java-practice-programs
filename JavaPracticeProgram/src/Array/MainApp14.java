package Array;

//14. Common elements in two string arrays
//
//Write a Java program to find common elements between two arrays (string values).

public class MainApp14 {
    public static void main(String[] args) {
        String[] arr1 = {"apple", "banana", "mango", "apple"};
        String[] arr2 = {"banana", "grapes", "apple", "apple"};
        int position = 0;
        String commonInArr[] = new String[arr1.length];

        for(int i = 0; i < arr1.length; i++){
            boolean alreadyAdded = false;
            for(int j = 0; j < position; j++){
                if(commonInArr[j].equals(arr1[i])){
                    alreadyAdded = true;
                    break;
                }
            }

            if(alreadyAdded) continue;

            for(int j = 0; j < arr2.length; j++){
                if(arr1[i].equals(arr2[j])){
                    commonInArr[position++] = arr1[i];
                    break;
                }
            }
        }

        for(int i = 0; i <  position; i++){
            System.out.print(commonInArr[i] + " ");
        }
    }
}
