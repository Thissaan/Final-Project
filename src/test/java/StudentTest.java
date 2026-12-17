import org.example.Address;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {

    private Department newDepartment() {
        return new Department("Computer Science");
    }

    private Student newStudent(Department department) {
        Address address = new Address(67, "Decarie", "Montreal", Address.Province.QC, "H1H1H1");
        return new Student("thissaan sellathurai", Student.Gender.MALE, address, department);

    }

    @Test
    void constructorNameIsTitleCase() {
        Student student = newStudent(newDepartment());
        String expected = "Thissaan Sellathurai";
        String result = student.getStudentName();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void constructorHasGeneratedId() {
        Student student = newStudent(newDepartment());
        boolean expected = true;
        boolean result = student.getStudentId().matches("S\\d{6}");
        Assertions.assertEquals(expected, result);
    }
}
