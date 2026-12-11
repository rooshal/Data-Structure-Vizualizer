import java.util.*;

public class trycatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a/b);
            return;
        }
        // catch(ArithmeticException e){
        //     System.out.println("Divided by zero error");
        // }
        catch(InputMismatchException e){
            System.out.println("error");
        }
        // catch(Exception e){
        //     System.out.println(e.getMessage());
        // }
        finally {
            System.out.println("finally block");
        }
        System.out.println("code done");
    }
}