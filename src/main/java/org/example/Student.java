package org.example;

import java.util.List;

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
}
