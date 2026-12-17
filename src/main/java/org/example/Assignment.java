package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    @Getter private List<Integer> scores;
    private static int nextId = 1;
    Random random = new Random();

    /**
     * Create an Assignment
     * @param assignmentName The name of the assignment
     * @param weight the weight of the assignment
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates average score of an Assignment
     * @return the average score
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        return count == 0 ? 0 : sum / count;
    }

    /**
     * Generates random scores for each student in the assignment
     */
    public void generateRandomScore() {
        for (int i = 0; i < scores.size(); i++) {
            scores.set(i, randomScore(random));
        }
    }

    /**
     * Generates a random score between the range [1, 10]
     * @param random generator
     * @return random score
     */
    public static int randomScore(Random random) {
        return randomScoreCase(random.nextInt(0, 11), random);
    }

    /**
     * Generates random score in the range of the number generated [0, 10]
     * @param number the random number from [0, 10]
     * @param random the random generator
     * @return a score in the range of the given number
     */
    public static int randomScoreCase(int number,Random random) {
        return switch (number) {
            case 0 -> random.nextInt(0, 60);
            case 1, 2 -> random.nextInt(60, 70);
            case 3, 4 -> random.nextInt(70, 80);
            case 5, 6, 7, 8 -> random.nextInt(80, 90);
            case 9, 10 -> random.nextInt(90, 101);
            default -> throw new IllegalStateException("Unexpected value: " + number);
        };
    }

    /**
     * Converts Assignment into a string
     * @return Assignment as a string
     */
    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId = " + assignmentId + '\'' +
                ", assignmentName = " + assignmentName + '\'' +
                ", weight = " + weight +
                '}';
    }
}
