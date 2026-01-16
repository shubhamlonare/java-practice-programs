package Array;

//10. Find max and min in an array
//
//Write a Java program to find the maximum and minimum value of an array.

public class MainApp10 {
    public static void main(String[] args) {
        int arr[] = {30,10,40,20,60,50};
        int temp = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.print("maximum value = " + arr[arr.length - 1] + " and minimum value is " + arr[0]);
    }
}
