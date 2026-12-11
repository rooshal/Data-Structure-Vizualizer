import java.util.*;
public class T {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a/b);
            throw new InputMismatchException("error nhi h");
        } 
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Final");
        }
    }
}

