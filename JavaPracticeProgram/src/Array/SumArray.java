package Array;

// 2. Sum all values in an array
//
//Write a Java program to sum values of an array.

public class SumArray {
    public static void main(String[] args) {
        int arr[] = {4,2,1,35,25,3};
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
