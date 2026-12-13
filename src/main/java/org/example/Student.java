package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(exclude = "registeredCourses")
@Getter
public class Student {
    private String studentId;
    private String studentName;
    @Setter private Gender gender;
    @Setter private Address address;
    @Setter private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
        nextId++;
    }

    /**
     * registers a course for this student and adds this student to the course
     * @param course the course
     * @return false if the course was already registered
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * drops a course and removes this student from the course
     * @param course the course
     * @return false if the course was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.removeStudent(this);
        return true;
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String courses = "";
        for (Course course : registeredCourses) {
            courses += "{courseId='" + course.getCourseId() + '\'' +
                    ", courseName='" + course.getCourseName() + '\'' +
                    ", departmentName='" + course.getDepartment().getDepartmentName() + '\'' +
                    '}';
        }
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[" + courses + "]" +
                '}';
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
