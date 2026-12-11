class parent {    
    void Hello() {
        System.out.println("Hello from parent class");
    }
}
class Intermediate extends parent{     
    void Morning() {
        System.out.println("Hello Good Morning from Intermediate class");
    }
}
class Child extends Intermediate {
    void afternoon() {
        System.out.println("Hello Good afternoon from child class");
    }
}
public class Iclass {
    public static void main(String[] args) {
        Child a = new Child();
        a.Hello();
        a.Morning();
        a.afternoon();
    }
}
