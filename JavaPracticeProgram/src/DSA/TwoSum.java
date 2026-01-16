package DSA;

import java.sql.Array;

public class TwoSum {
    public static void main(String[] args) {
        int arr[] = {2,3,4,6,7}; int target = 15;

        int i = 0; int j = arr.length -1;

        while (i < j){
            if(arr[i] + arr[j] == target){
                System.out.println(arr[i]+","+ arr[j]);
                return;
            }
            else if(arr[i] + arr[j] < target){
                i++;
            }
            else if(arr[i] + arr[j] > target){
                j--;
            }
        }
        System.out.println("no match found!!");
    }
}
