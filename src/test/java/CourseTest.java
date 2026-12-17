import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {

    private Department newDepartment() {
        return new Department("Computer Science");
    }

    private Student newStudent(Department department, String name) {
        Address address = new Address(67, "Decarie", "Montreal", Address.Province.QC, "H1H1H1");
        return new Student(name, Student.Gender.MALE, address, department);
    }

    @Test
    void constructor_CourseName_TitleCase() {
        Course course = new Course("computer science", 3, newDepartment());
        String expected = "Computer Science";
        String result = course.getCourseName();
        Assertions.assertEquals(expected, result);

    }

    @Test
    void isAssignmentWeightValidSumsTo100() {

        Course course = new Course("Computer Science", 3, newDepartment());
        course.addAssignment("A1", 40);
        course.addAssignment("A2", 60);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);

    }
}
