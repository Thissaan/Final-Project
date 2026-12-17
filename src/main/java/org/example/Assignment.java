package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
