class Manager {
    void doYourJob() {
        System.out.println("Apna kam kr");
    }
}
class Developer extends Manager {
    void doYourJob() {
        System.out.println("Developer Apna kam kr");
        super.doYourJob();
    }
}
public class Oride {
    public static void main(String args[]) {
        Developer d = new Developer();
        d.doYourJob();
        Manager a = new Manager();
        a.doYourJob();

    }
}
