import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    @Test
    void calcAssignmentAvg() {
        Assignment assignment = new Assignment("Exam01", 20);
        assignment.getScores().add(80);
        assignment.getScores().add(91);
        double expectedResult = 85.5;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcAssignmentAvg_SkipsNull() {
        Assignment assignment = new Assignment("Exam01", 20);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        double expectedResult = 80;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcAssignmentAvg_NoScores() {
        Assignment assignment = new Assignment("Exam01", 20);
        double expectedResult = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void generateRandomScore() {
        Assignment assignment = new Assignment("Exam01", 20);
        for (int i = 0; i < 1000; i++) {
            assignment.getScores().add(null);
        }
        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void toString_ContainsName() {
        Assignment assignment = new Assignment("Exam01", 20);
        boolean expectedResult = true;
        boolean result = assignment.toString().contains("Exam01");

        Assertions.assertEquals(expectedResult, result);
    }
}