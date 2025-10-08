public class Assignment extends CourseContent implements Submittable {
    public Assignment(String title, int points) {
        super(title, points);
    }

    @Override
    public Submission submit(Student student, String answerText) {
        return new Submission(this, student, answerText);
    }

    @Override
    public double grade(Submission submission) {
        int length = submission.getAnswerText().length();

        return Math.min(getPoints(), length * 0.5);
    }
}
