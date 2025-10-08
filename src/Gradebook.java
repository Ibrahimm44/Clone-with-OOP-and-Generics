

import java.util.*;

    public class Gradebook <T extends Gradable> {
    private Map<Student, List<Double>> scores = new HashMap<>();

    public void recordScore(Student student, double score) {
        scores.computeIfAbsent(student, k -> new ArrayList<>()).add(score);
    }

    public List<Double> getScores(Student student) {
        return scores.getOrDefault(student, Collections.emptyList());
    }

    public double getAverage(Student student) {
        List<Double> list = getScores(student);
        if (list.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double d : list) {
            sum += d;
        }
        return sum / list.size();
    }
}
