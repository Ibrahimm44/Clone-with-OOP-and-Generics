
    public class Instructor  extends User {
    public Instructor(String name, String email) {
        super(name, email);
    }


    public void notify(String message) {
        System.out.println("[To Instructor] " + getName() + ": " + message);
    }
}
