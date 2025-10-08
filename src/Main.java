import java.util.*;

    public static void main(String[] args) {
        System.out.println("🎓 Welcome to the LMS!");

        Course course = new Course("Intro to Java");
        System.out.println("\nCourse Created: " + course.getName());

        Instructor instructor = new Instructor("Prof. Smith", "smith@university.edu");
        Student alice = new Student("Alice", "alice@student.edu");
        Student bob = new Student("Bob", "bob@student.edu");

        course.enrollUser(instructor);
        course.enrollUser(alice);
        course.enrollUser(bob);

        Assignment assignment = new Assignment("HW1: Basics", 10);
        Quiz quiz = new Quiz("Quiz 1: Java", 5);
        course.addContent(assignment);
        course.addContent(quiz);

        List<Submission> submissions = new ArrayList<>();
        submissions.add(assignment.submit(alice, "Variables and loops"));
        submissions.add(quiz.submit(alice, "Java is cool"));
        submissions.add(assignment.submit(bob, "Loops only"));
        submissions.add(quiz.submit(bob, "Python is cool"));

        Gradebook<CourseContent> gradebook = new Gradebook<>();

        for (Submission sub : submissions) {
            CourseContent content = sub.getContent();
            double score = content.grade(sub);
            gradebook.recordScore(sub.getStudent(), score);
            System.out.printf("Graded %s for %s: %.1f/%.0f\n",
                    content.getTitle(), sub.getStudent().getName(), score, (double) content.getPoints());
        }

        for (User user : course.getUsers()) {
            if (user instanceof Student) {
                Student student = (Student) user;
                List<Double> scores = gradebook.getScores(student);
                double avg = gradebook.getAverage(student);
                System.out.printf("\nScores for %s: %s\n", student.getName(), scores);
                student.notify(String.format("Your average is %.2f", avg));
            }
        }
    }
