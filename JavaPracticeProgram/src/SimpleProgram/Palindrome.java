package SimpleProgram;

public class Palindrome {
    public static void main(String[] args) {
        String name = "madam";
        char[] a = name.toCharArray();
        String name2 = "";
        for(int i = a.length-1; i >= 0; i--){
            name2 += a[i];
        }

        String result = name.equals(name2) ? "yes it is palindrome" : "no it is not palindrome";
        System.out.println(result);
    }
}
