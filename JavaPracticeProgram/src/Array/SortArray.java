package Array;

public class SortArray {
    void stringSort(){
        String arr[] = {"banana", "apple", "grape", "orange"};
        String temp;

        for(
                int i = 0;
                i<arr.length;i++)

        {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].compareTo(arr[j]) > 0) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for(
                String s :arr)

        {
            System.out.print(s + " ");
        }
    }

    void intSort(){
        int arr[] = {2,4,2,1,5,6,3,26,25,6};
        int temp = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

            }

        }
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");;
        }
    }
    public static void main(String[] args) {
        SortArray sortArray = new SortArray();
        sortArray.intSort();
        System.out.println();
        sortArray.stringSort();
    }
}


