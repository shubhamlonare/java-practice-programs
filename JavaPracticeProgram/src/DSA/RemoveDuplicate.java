package DSA;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int arr[] = {1,1,1,1,3,3,3,6,6,6,6,7,7};

        int i = 0;
        int unique = 1;
        int j = 1;

        while(j < arr.length){
            if(arr[i] == arr[j]){
                j++;
            }else if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
                unique++;
                j++;
            }
        }
        for (int x = 0; x < arr.length; x++){
            System.out.println(arr[x]);
        }

    }
}
