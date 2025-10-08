

public class Student extends User {
    public Student(String name, String email) {
        super(name, email);
    }


    public void notify(String message) {
        System.out.println("[To Student] " + getName() + ": " + message);
    }
}



