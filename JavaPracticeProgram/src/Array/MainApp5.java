package Array;

//5. Check if array contains a specific value

// Write a Java program to test if an array contains a specific value.


public class MainApp5 {
    public static void main(String[] args) {
        int arr[] = {3,4,2,46,3,2,5};
        int target = 4;
        boolean result = false;
        for(int i = 0; i < arr.length; i++){
            result = true;
        }
        if(result){
            System.out.print("Value contains in array");
        }else{
            System.out.println("Value is not in array");
        }
    }
}
