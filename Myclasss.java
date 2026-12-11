
class Student {
    // public String toString() {
    //     return "Student class";
    // }
 }  

public class Myclasss {
    public static void main(String[] args) {
        Student a = new Student();
        Student b = new Student();
        System.out.println(a);
        System.out.println(a.getClass());
        System.out.println(a.hashCode());
        System.out.println(a == b);
    }
}
