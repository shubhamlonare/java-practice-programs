package Array;

//17. Find second largest array element
//
//Write a Java program to find the second largest element in an array.

public class MainApp17 {
    public static void main(String[] args) {
        int arr[] = {10,40,20,50,20,10};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.print("Second Largest " + secondLargest);
    }
}
