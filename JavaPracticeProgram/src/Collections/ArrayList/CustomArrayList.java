package Collections.ArrayList;

import java.util.List;

public class CustomArrayList {

    int[] arr = new int[5];
    int size = 0;

    void add(int value){
        if(size == arr.length){
            int[] newArr = new int[arr.length * 2 + 1];
            for(int i = 0; i < arr.length; i++){
                newArr[i] = arr[i];
            }
            arr=newArr;
        }
        arr[size++] = value;
    }

    int size(){
        return size;
    }

    int get(int i){
        return arr[i];
    }

    public static void main(String[] args) {
        CustomArrayList cusArr = new CustomArrayList();

        cusArr.add(10);
        cusArr.add(10);
        cusArr.add(10);
        cusArr.add(10);

        for(int i = 0; i < cusArr.size(); i++){
            System.out.println(cusArr.get(i));
        }
        System.out.println(cusArr.arr.length);
    }
}
