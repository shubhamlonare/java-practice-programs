package SimpleProgram;

public class MaximumAndMinimumOccuringChar {
    public static void main(String[] args) {
        String string = "Programming";


        int max = 0;
        int min = string.length();;

        char maxChar = string.charAt(0);
        char minChar = string.charAt(0);

        for(int i = 0; i < string.length(); i++){
            char c = string.charAt(i);
            int count = 0;
            for(int j = 0; j < string.length(); j++){
                if(string.charAt(j) == c){
                    count++;
                }
            }

            if(max < count){
                max = count;
                maxChar = c;
            }
            if (count < min) {
                min = count;
                minChar = c;
            }
        }

        System.out.println("Max occurring char: " + maxChar);
        System.out.println("Min occurring char: " + minChar);
    }
}
