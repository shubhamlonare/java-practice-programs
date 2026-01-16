package SimpleProgram;

public class NumberOfWordsInString {
    public static void main(String[] args) {
        String string = "Hello World co";

        int result = string.split(" ").length;
        System.out.println(result);
    }
}
