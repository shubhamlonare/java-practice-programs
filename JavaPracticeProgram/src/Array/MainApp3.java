package Array;

//3. Print a 10x10 grid of dashes
//
//Write a Java program to print the following grid.
//
//Expected Output :
//
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -
//- - - - - - - - - -

public class MainApp3 {

    public static void main(String[] args) {

        int n = 10;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++ ){
                System.out.print("-");
            }
            System.out.println();
        }
    }

}
