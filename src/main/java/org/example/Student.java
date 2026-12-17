package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Registers a course to a Student's course list and adds student to the course
     * @param course the course to register
     * @return true if it is registered and false if null or already registered
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.registerStudent(this);

        return true;
    }

    /**
     * Drops the course from the student's course list and removes student from the course
     * @param course The course to be dropped
     * @return true if course is dropped and false if course isn't registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.dropStudent(this);

        return true;
    }

    /**
     * Creates a student and generates an id for the student
     * @param studentName The name of the student
     * @param gender The gender of the student
     * @param address The address of the student
     * @param department The department of the student
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Converts a student to a simple string
     * @return the studentId, studentName and departmentName in a simple string format
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId = " + studentId + '\'' +
                ", studentName = " + studentName + '\'' +
                ", departmentName = " + department.getDepartmentName() + '\'' +
                '}';
    }

    /**
     * Converts the student to a string with id, name, gender, address, department and registered courses
     * @return The student as a string
     */
    @Override
    public String toString() {
        String stringCourses = "";

        for (int i = 0; i < registeredCourses.size(); i++) {
            Course course = registeredCourses.get(i);
            stringCourses += (i == 0 ? "" : ", ") + "{courseId = " + course.getCourseId() + '\'' +
                    ", courseName = " + course.getCourseName() + '\'' +
                    ", departmentName= " + course.getDepartment().getDepartmentName() + "}";
        }

        return "Student{" +
                "studentId = " + studentId + '\'' +
                ", studentName = " + studentName + '\'' +
                ", gender = " + gender + '\'' +
                ", address = " + address + '\'' +
                ", department = " + department + '\'' +
                ", registeredCourses[ = " + stringCourses + "]" +
                '}';

    }
}
