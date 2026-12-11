interface A {
    void print();
}
interface B {
    void hello();
}
class Child implements A,B {
    public void print(){
        System.out.println("Print function");
    }
    public void hello() {
        System.out.println("Hello fucntion");
    }
}
public class implement {
    public static void main(String[] args) {
        Child c = new Child();
        c.print();
        c.hello();
    }
}
