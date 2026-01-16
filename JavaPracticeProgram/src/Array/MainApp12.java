package Array;

//12. Find duplicates in integer array
//
//Write a Java program to find duplicate values in an array of integer values.

public class MainApp12 {
    public static void main(String[] args) {
        int arr[] = {10, 10, 10, 30, 40, 30, 30};
        int duplicateArr[] = new int[arr.length];
        int position = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyAdded = false;

            for (int k = 0; k < position; k++) {
                if (duplicateArr[k] == arr[i]) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (alreadyAdded) continue;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    duplicateArr[position++] = arr[i];
                    break;
                }
            }
        }

        for (int i = 0; i < position; i++) {
            System.out.print(duplicateArr[i] + " ");
        }
    }
}
