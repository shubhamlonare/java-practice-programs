package Array;

//4. Calculate average of array elements
//
//Write a Java program to calculate the average value of array elements.

public class MainApp4 {

    public static void main(String[] args) {
        int arr[] = {10,2,4,21,64,3};
        int sum = 0;

        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }

        int result = sum/arr.length;
        System.out.println(result);

    }

}
