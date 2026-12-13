package org.example;

import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@ToString
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    /**
     * claculates the average score of an assigment
     * @return the average score of the assigment
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return (double) sum / count;
    }

    /**
     * generates a random score for assignments
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int roll = random.nextInt(11);
            int score;

            if (roll == 0) {
                score = random.nextInt(60);
            } else if (roll <= 2) {
                score = random.nextInt(60, 70);
            } else if (roll <= 4) {
                score = random.nextInt(70, 80);
            } else if (roll <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
        nextId++;
    }

}
