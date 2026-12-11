import java.util.*;
public class vyom {
    public static void sum(int a, int b) {
        System.out.println("Add two number");
        System.out.println(a+b);
    }
    public static void sum(int a, int b, int c) {
        System.out.println("Add three number");
        System.out.println(a+b+c);
    }

public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    sum(2,15,20);

}
}