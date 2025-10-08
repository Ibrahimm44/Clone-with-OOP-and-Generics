
    public abstract class CourseContent implements Gradable {
    private String title;
    private int points;

    public CourseContent(String title, int points) {
        this.title = title;
        this.points = points;
    }

    public String getTitle() {
        return title;
    }

    public int getPoints() {
        return points;
    }
}
