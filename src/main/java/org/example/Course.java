package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private static int nextId = 1;
    private List<Integer> finalScores;

    private static final double TOTAL_WEIGHT = 100;
    private static final double EPSILON = 0.00001;

    /**
     * Create a course with a generated id. If department is invalid, everything is null
     * @param courseName the title of the course
     * @param credits the credits of the course
     * @param department the department that the course belongs in
     */
    public Course(String courseName, double credits, Department department) {
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();

        if (department != null && department.getDepartmentId() != null && courseName != null) {
            this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
            this.courseName = Util.toTitleCase(courseName);
            this.credits = credits;
            this.department =department;
        }
    }

    /**
     * Checks if the sum of the weights of all assignments adds to 100%
     * @return true if the sum is 100%, else false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - TOTAL_WEIGHT) < EPSILON;
    }

    /**
     * Adds the student to the course with null score for assignments and final score
     * @param student The student to be added
     * @return true if the student was added and false if student is null or already registered
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * Drops student from the course and removes their scores.
     * @param student The student to be dropped
     * @return true if student is dropped and false if student is not registered
     */
    public boolean dropStudent(Student student) {
        int idx = registeredStudents.indexOf(student);
        if (idx < 0) {
            return false;
        }

        registeredStudents.remove(idx);
        for (Assignment assignment : assignments) {
            assignment.getScores().remove(idx);
        }
        finalScores.remove(idx);

        return true;
    }

    /**
     * Calculates the weighted average score of every registered student
     * @return the weighted average score
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < averages.length; i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / TOTAL_WEIGHT;
                }
            }

            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName The name of the assignment
     * @param weight the weight of the assignment in percent
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);

        return true;
    }

    /**
     * Generates for each student a random score for each assignment and
     * Calculates the final score for each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * build a table with the scores of the course, the assignment averages and the final scores
     * @return the table as a string
     */
    public String scoreTable() {
        String table = "Course: " + courseName + "(" + courseId + ")\n";

        table += String.format("%26s", "");
        for (Assignment assignment : assignments) {
            table += String.format("%15s", assignment.getAssignmentName());
        }
        table += String.format("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            table += String.format("        %-18s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                table += String.format("%15s", assignment.getScores().get(i));
            }
            table += String.format("%15s\n", finalScores.get(i));
        }
        table += String.format("        %-18s", "Average");
        for (Assignment assignment : assignments) {
            table += String.format("%15.0f", assignment.calcAssignmentAvg());
        }
        table += "\n";

        return table;
    }

    /**
     * Prints the scores of the course as a table
     */
    public void displayScores() {
        System.out.print(scoreTable());
    }

    /**
     * Converts a course to a simplified string
     * @return a string
     */
    public String toSimplifiedString() {
        return "Course{" +
                "courseId = " + courseId + '\'' +
                ", courseName = " + courseName + '\'' +
                ", credits = " + credits + '\'' +
                ", departmentName = " + department.getDepartmentName() + '\'' +
                '}';
    }

    /**
     * Converts Course into a string
     * @return Course as a string
     */
    @Override
    public String toString() {
        String studentsString = "";
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsString += (i == 0 ? "" : ", ") + registeredStudents.get(i).toSimplifiedString();
        }

        return "Course{" +
               "courseId = " + courseId + '\'' +
               ", courseName = " + courseName + '\'' +
               ", credits = " + credits + '\'' +
               ", departmentName = " + department.getDepartmentName() + '\'' +
               ", assignments = " + assignments + '\'' +
               ", registeredStudents = [" + studentsString + "]" +
                "}\nAssignment weights valid: " + isAssignmentWeightValid();
    }
}
