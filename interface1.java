interface Human {
    void eat();       //abstract function
}
class Indian implements Human {
    @Override 
    public void eat() {
        System.out.println("Eat function");
    }
}
public class interface1 {
    public static void main(String[] args) {
        Indian a = new Indian();
        a.eat();
    }
}
