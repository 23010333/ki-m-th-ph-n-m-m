package vn.edu.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScoreAnalyzerPathCoverageTest {
    @Test
    void nullInputTakesNullGuardExceptionPath() {
        assertThrows(IllegalArgumentException.class, () -> ScoreAnalyzer.countPassing(null));
    }

    @Test
    void moreThanTwoScoresTakesLengthGuardExceptionPath() {
        assertThrows(IllegalArgumentException.class, () -> ScoreAnalyzer.countPassing(new int[]{10, 20, 30}));
    }

    @Test
    void emptyArraySkipsLoopBody() {
        assertEquals(0, ScoreAnalyzer.countPassing(new int[]{}));
    }

    @Test
    void oneFailingScoreTakesFalseBranchOnce() {
        assertEquals(0, ScoreAnalyzer.countPassing(new int[]{49}));
    }

    @Test
    void onePassingScoreTakesTrueBranchOnce() {
        assertEquals(1, ScoreAnalyzer.countPassing(new int[]{50}));
    }

    @Test
    void twoFailingScoresTakeFalseBranchTwice() {
        assertEquals(0, ScoreAnalyzer.countPassing(new int[]{10, 49}));
    }

    @Test
    void failingThenPassingScoreTakesFalseThenTrueBranches() {
        assertEquals(1, ScoreAnalyzer.countPassing(new int[]{10, 50}));
    }

    @Test
    void passingThenFailingScoreTakesTrueThenFalseBranches() {
        assertEquals(1, ScoreAnalyzer.countPassing(new int[]{50, 10}));
    }

    @Test
    void twoPassingScoresTakeTrueBranchTwice() {
        assertEquals(2, ScoreAnalyzer.countPassing(new int[]{50, 100}));
    }
}
