package Array;

//7. Remove specific element from array
//
//Write a Java program to remove a specific element from an array.

public class MainApp7 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int remove = 20;
        int index = 0;

        int newArr[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] != remove){
                newArr[index] = arr[i];
                index++;
            }
        }
        for(int i = 0; i < newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}
