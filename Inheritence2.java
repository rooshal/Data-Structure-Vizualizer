class Parent {
    Parent() {
        System.out.println("Parent class constructor");
    }
}
class Intermediate extends Parent{
    Intermediate(String name) {
        System.out.println("Intermediate class -> "+name);
    }
}
class Child extends Intermediate {
    Child() {
        super("Section J");
        System.out.println("Child");
    }
}
public class Inheritence2 {
    public static void main(String args[]) {
        Child a = new Child();
    }
}
