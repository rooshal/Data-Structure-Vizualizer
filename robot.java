import java.util.*;
class Car{
    int speed;
    Car(int speed) {
        this.speed = speed;
    }
    void calculate(int distance) {
        System.out.println("Time = "+distance/speed);
    }
}

public class robot{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Car bmw = new Car(500);
        bmw.calculate(3000);
        

    }
}