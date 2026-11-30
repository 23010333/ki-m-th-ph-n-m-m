package vn.edu.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScoreAnalyzerStatementCoverageTest {
    @Test
    void countsPassingAndFailingScores() {
        assertEquals(2, ScoreAnalyzer.countPassing(new int[]{35, 50}));
    }

    @Test
    void returnsZeroWhenNoScorePasses() {
        assertEquals(0, ScoreAnalyzer.countPassing(new int[]{20, 49}));
    }

    @Test
    void rejectsNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> ScoreAnalyzer.countPassing(null));
    }

    @Test
    void rejectsMoreThanTwoScores() {
        assertThrows(IllegalArgumentException.class,
                () -> ScoreAnalyzer.countPassing(new int[]{50, 60, 70}));
    }
}
