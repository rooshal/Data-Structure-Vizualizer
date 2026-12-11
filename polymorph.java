class Add {
    void sum (int a, double b) {
        System.out.println(a+b);
    }
    void sum(int a, double b, double c) {
        System.out.println(a+b+c);
    }
    void sum(double d, double a) {
        System.out.println(d+a);
    }
    void sum(double g,int f) {
        System.out.println(g+f);
    }
}
public class polymorph {
    public static void main(String[] args) {
        Add a = new Add();
        a.sum(2,3.5,6.7);
    }
}
