package ExceptionHandling;

//1. What is Exception Handling in Java?
//Answer: Exception handling is a mechanism to handle runtime errors so the program continues running smoothly.



public class MainApp1 {
    public static void main(String[] args) {
        try{
            int result = 10/0;
            System.out.println(result);
        }catch ( ArithmeticException e){
            System.out.println(e);
        }

    }
}
