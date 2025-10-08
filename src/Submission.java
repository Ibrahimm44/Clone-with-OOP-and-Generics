public class Submission {
    private CourseContent content;
    private Student student;
    private String answerText;

    public Submission(CourseContent content, Student student, String answerText) {
        this.content = content;
        this.student = student;
        this.answerText = answerText;
    }

    public CourseContent getContent() { return content; }

    public Student getStudent() { return student; }

    public String getAnswerText() { return answerText; }
}