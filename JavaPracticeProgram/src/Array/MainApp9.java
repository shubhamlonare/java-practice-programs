package Array;

//9. Insert element at specific position
//
//Write a Java program to insert an element (specific position) into an array.

public class MainApp9 {
    public static void main(String[] args) {
        int arr[] = {10,30,40,50};
        int value = 20;
        int position = 1;
        int newArr[] = new int[arr.length + 1];

        for(int i = 0; i < newArr.length; i++){
            if(i < position){
                newArr[i] = arr[i];
            } else if(i == position){
                newArr[i] = value;
            } else {
                newArr[i] = arr[i - 1];
            }
        }
        for(int i = 0; i < newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}
