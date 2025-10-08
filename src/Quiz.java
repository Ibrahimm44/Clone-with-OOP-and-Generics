    public class Quiz extends CourseContent implements Submittable {
    public Quiz(String title, int points) {
        super(title, points);
    }

    @Override
    public Submission submit(Student student, String answerText) {
        return new Submission(this, student, answerText);
    }

    @Override
    public double grade(Submission submission) {

        String ans = submission.getAnswerText().toLowerCase();
        if (ans.contains("java")) {
            return getPoints();
        } else {
            return getPoints() / 2.0;
        }
    }
}
