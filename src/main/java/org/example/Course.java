package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(exclude = {"registeredStudents", "finalScores"})
@Getter
public class Course {
    private String courseId;
    private String courseName;
    @Setter private double credits;
    @Setter private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
        nextId++;
    }

    /**
     * checks if the weights of all the assignments add up to 100
     * @return true if the total weight is 100
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return Math.abs(sum - 100) < 0.001;
    }

    /**
     * adds a student to the course, with an empty score for every assignment
     * @param student the student
     * @return false if the student was already in the course
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        student.registerCourse(this);
        return true;
    }

    /**
     * calculates the weighted average of every student, a missing score counts as 0
     * @return the averages, in the same order as registeredStudents
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    sum += score * assignment.getWeight();
                }
            }
            averages[i] = (int) Math.round(sum / 100);
        }
        return averages;
    }

    /**
     * Adds an assigments
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     * @return true if the assigment was set correctly and added
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%25s", "");
        for (Assignment assignment : assignments) {
            System.out.printf(" %14s", assignment.getAssignmentName());
        }
        System.out.printf(" %14s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%25s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf(" %14s", assignment.getScores().get(i));
            }
            System.out.printf(" %14s%n", finalScores.get(i));
        }

        System.out.printf("%25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf(" %14d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }



    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String students = "";
        for (Student student : registeredStudents) {
            students += student.toSimplifiedString();
        }

        String weightMessage;
        if (isAssignmentWeightValid()) {
            weightMessage = "Assignment weights are valid";
        } else {
            weightMessage = "Assignment weights are not valid";
        }

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=[" + students + "]" +
                "}\n" + weightMessage;
    }

    /**
     * removes a student from the course, together with their scores
     * @param student the student
     * @return false if the student was not in the course
     */
    public boolean removeStudent(Student student) {
        int index = registeredStudents.indexOf(student);
        if (index == -1) {
            return false;
        }
        registeredStudents.remove(index);
        for (Assignment assignment : assignments) {
            assignment.getScores().remove(index);
        }
        finalScores.remove(index);
        student.dropCourse(this);
        return true;
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}
