package Array;

//11. Reverse an integer array
//
//Write a Java program to reverse an array of integer values.

public class MainApp11 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int newArr[] = new int[arr.length];
        int position = arr.length -1 ;
        for(int i = 0; i < arr.length; i++){
            newArr[position] = arr[i];
            position--;
        }

        for(int i = 0; i < newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }

    }
}
