import java.util.*;

public class Course {
    private String name;
    private List<User> users = new ArrayList<>();
    private List<CourseContent> contents = new ArrayList<>();

    public Course(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void enrollUser(User user) {
        users.add(user);
    }

    public void addContent(CourseContent content) {
        contents.add(content);
    }

    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public List<CourseContent> getContents() {
        return Collections.unmodifiableList(contents);
    }
}