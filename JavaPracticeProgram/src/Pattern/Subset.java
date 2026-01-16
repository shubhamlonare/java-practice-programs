package Pattern;

public class Subset {
    public static void main(String[] args) {
        int n[] = {1,2,3,4,5};

        int x = 1;
        for(int i = 0; i < n.length; i++){
            for(int j = i; j < n.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.print(n[k]);
                }
                System.out.println();

            }
        }
    }
}
