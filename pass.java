import java.util.*;
public class pass {
    public static int[]add(int a[]) {
        a[0] = 100;
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        Arrays.fill(arr,5);
        int b[] = add(arr);
        System.out.println(Arrays.toString(b));
    }
    

}