import java.util.*;
class Student{
    String name;
    Student() {                        //default constructor
        name = "Ridhima";
    }
    Student (String x) {               //parameterised
        name = x;
    }
    Student(Student x){                //copy contrusctor
        name = x.name;
    }
}
public class stud {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Student roo = new Student();
        Student R = new Student("Ridhima");
        Student riya = new Student(R);
        System.out.println(R.name);
        System.out.println(roo.name);
        System.out.println(riya.name);
    }
}