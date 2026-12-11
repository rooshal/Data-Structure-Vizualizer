class Rungta {    
    int x = 20;  //parent
    void Greating() {
        System.out.println("Welcome to parent");
    }
}
class CSE extends Rungta{     //child
    void Hello() {
        System.out.println("Welcome to CSE");
    }
}
public class Inheritence {
    public static void main(String[] args) {
        CSE a = new CSE();
        a.Greating();
        a.Hello();
        System.out.println(a.x);
    }
}
