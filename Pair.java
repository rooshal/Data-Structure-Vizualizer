
import java.util.Scanner;

class pain{
    int first;
    String second;
    void print(){
        System.out.println(first);
        System.out.println(second);
    }
}
public class Pair{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        pain a = new pain();
        pain b = new pain();
        a.first = 10;
        a.second = "chinky";
        b.first = 20;
        b.second = "roo";
        a.print();
        b.print();
    }
}