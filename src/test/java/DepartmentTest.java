import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {

    @Test
    void isDepartmentNameValid() {
        String name = "Computer Science";

        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(name);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValidContainsDigits() {
        String name = "Computer 520";

        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(name);

        Assertions.assertEquals(expected, result);
    }
}
