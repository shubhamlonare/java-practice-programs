package Array;

//15. Common elements in two integer arrays

//Write a Java program to find common elements between two integer arrays.

public class MainApp15 {
    public static void main(String[] args) {
        int arr1[] = {10,20,30,10,20,30,10};
        int arr2[] = {10,30,80,60,30,30,20};

        int commonNumber[] = new int[arr1.length];
        int position = 0;

        for(int i = 0; i < arr1.length; i++){
            boolean alreadyAdded = false;

            for(int j = 0; j <  position; j++){
                if(commonNumber[j] == arr1[i]){
                    alreadyAdded = true;
                    break;
                }
            }

            if(alreadyAdded) continue;

            for(int j = 0; j < arr2.length; j++){
                if(arr1[i] == arr2[j]){
                    commonNumber[position++] = arr1[i];
                    break;
                }
            }
        }

        for(int i = 0; i < position; i++){
            System.out.print(commonNumber[i] + " ");
        }
    }
}
