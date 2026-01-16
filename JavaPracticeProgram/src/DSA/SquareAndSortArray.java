package DSA;

import javax.sound.midi.Soundbank;

public class SquareAndSortArray {
    public static void main(String[] args) {
        int arr[] = {-5,-4,-3,-2,-1, 0,1,2,3};

        int left = 0;
        int right = arr.length - 1;
        int arr1[] = new int[arr.length];
        int position = arr.length - 1;

        while(left <= right){
            int sqrLeft = arr[left] * arr[left];
            int sqrRight = arr[right] * arr[right];

            if(sqrLeft < sqrRight){
                arr1[position] = sqrRight;
                position--;
                right--;
            }else{
                arr1[position] = sqrLeft;
                position--;
                left++;
            }
        }
        for(int x = 0; x < arr1.length; x++){
            System.out.print(arr1[x]+" ");
        }
    }
}
