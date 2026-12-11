import java.util.*;

class Bank {
    private int balance;
    Bank() {               //default contructor
        balance = 0;
    }
    Bank(int val) {        // Parameter constructor
        balance = val;
    }
    Bank(Bank a) {         // copy constructor
        this.balance = a.balance;
    }
    int getter() {
        return balance;
    }
    void setter(int val) {
        balance = val;
    }
}
public class Myclass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank a = new Bank();
        a.setter(100);
        System.out.println(a.getter());
        
    }
}