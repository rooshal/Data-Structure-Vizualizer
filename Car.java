import java.util.*;
public class Car {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
    }
}
class Car {
   int speed;

   Car(int var1) {
      this.speed = var1;
   }

   void calculate(int var1) {
      int var10001 = var1 / this.speed;
      System.out.println("Time = " + var10001);
   }
}
