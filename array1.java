import java.util.*;

public class array1{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // int arr[][] = {
        //     {1,2},
        //     {3,4,5},
        //     {6,7,8,9}
        // };
        // int a[][] = new int[][] {
        //     {1,2},
        //     {3,4,5},
        //     {6,7,8,9}
        // };
        // int b[][] = new int[3][4];
        // int [][] c = new int[3][4];
        // int [] d[] = new int[3][4];
        // int []e[] = new int[3][4];
        int arr[][]= new int[3][4];
        for(int row = 0; row<3; row++) {
            for(int col = 0; col<4; col++) {
                arr[row][col] = sc.nextInt();
            }
        }
        for(int row = 0; row<3; row++) {
            for(int col = 0; col<4; col++) {
                System.out.print(arr[row][col]+" ");
            }
            System.out.println();
        }
     }

}
