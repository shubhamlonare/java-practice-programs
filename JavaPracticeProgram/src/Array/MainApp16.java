package Array;

//16. Remove duplicates from array
//
//Write a Java program to remove duplicate elements from an array.

public class MainApp16 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,20,30,30,30};

        int uniqueElements[] = new int[arr.length];
        int position = 0;

        for(int i = 0; i < arr.length; i++){
            boolean alreadyAdded = false;

            for(int j = 0; j < position; j++){
                if(uniqueElements[j] == arr[i]){
                    alreadyAdded = true;
                    break;
                }
            }

            if(alreadyAdded) continue;

            for(int j = 0; j < arr.length; j++){
                if(arr[i] != arr[ j + 1 ]) {
                    uniqueElements[position++] = arr[i];
                    break;
                }
            }
        }

        for(int i = 0; i < position; i++){
            System.out.print(uniqueElements[i] + " ");
        }
    }
}
