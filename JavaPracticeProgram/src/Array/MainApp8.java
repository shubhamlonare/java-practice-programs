package Array;

//8. Copy array using iteration
//
//Write a Java program to copy an array by iterating the array.

public class MainApp8 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int newArr[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            newArr[i] = arr[i];
        }

        for(int i = 0; i <  arr.length; i++){
            System.out.print(newArr[i] + " ");
        }

    }
}
