class Manager {
    void doYourJob() {
        System.out.println("Apna kam karo");
    }
}
class Developer extends Manager {
    @Override
    void doYourJob() {
        System.out.println("Developer: apna kam karo");
    }
}
public class runtime {
    public static void main(String[] args) {
        Manager a = new Developer();
        a.doYourJob();
        a = new Manager();
        a.doYourJob();
    }
}
