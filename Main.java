import java.util.*;
class SBI{
    String name;
    double balance;
    String bankName;
    String Number;
    SBI(String name, String bankName, String Number){
        this.name = name;
        this.bankName = bankName;
        this.number = number;
    }
    //void input(String n, double b, String c, String no){
        // name = n;
        // balance = b;
        // bankName = c;
        // Number = no;
    //}
    void printbalance(){
        System.out.println(balance);
    }
    void printname(){
        System.out.println(name);
    }
    void printbankName(){
        System.out.println(bankName);
    }
    void printNumber(){
        System.out.println(Number);
    }
}
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        SBI s = new SBI("Ridhima", "Canara","2718927");
        //s.input("Rooshal",10000,"ICICI","92448110");
        s.printNumber();
        s.printbankName();
        s.printname();
    }
}