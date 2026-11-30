package vn.edu.demo;

/**
 * Counts passing scores. A score of 50 or higher is considered passing.
 * This demo limits input to two scores so its control-flow paths are finite.
 */
public final class ScoreAnalyzer {
    private ScoreAnalyzer() {
    }

    public static int countPassing(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Scores must not be null");
        }
        if (scores.length > 2) {
            throw new IllegalArgumentException("At most two scores are supported");
        }

        int passed = 0;
        for (int score : scores) {
            if (score >= 50) {
                passed++;
            }
        }
        return passed;
    }

    public static void main(String[] args) {
        int[] scores = {35, 50, 72, 49, 90};
        // Keep the demonstration input within the supported limit.
        int[] sample = {35, 72};
        System.out.println("Number of passing scores: " + countPassing(sample));
    }
}