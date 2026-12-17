import org.junit.jupiter.api.Test;

public class AssignmentTest {

    @Test
    void calcAssignmentAvg() {
        Assignment assignment = new Assignment("Quiz01",10);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.00001);

    }

    @Test
    void calcAssignmentAvg_NoScores() {
        Assignment assignment = new Assignment("Quiz01",10);

        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.00001);

    }
}
