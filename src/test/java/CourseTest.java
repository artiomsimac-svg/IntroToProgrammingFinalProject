import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class CourseTest {

    @Test
    void setCourseName() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.setCourseName("programming 2");
        String expectedResult = "Programming 2";
        String result = course.getCourseName();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isAssignmentWeightValid() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        boolean expectedResult = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isAssignmentWeightValid_NotEnough() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Exam01", 60);
        boolean expectedResult = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerStudent() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        boolean expectedResult = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerStudent_Twice() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.registerStudent(student);
        boolean expectedResult = false;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerStudent_AddsCourseToStudent() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.registerStudent(student);
        boolean expectedResult = true;
        boolean result = student.getRegisteredCourses().contains(course);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void addAssignment_AfterRegistration() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        course.addAssignment("Exam01", 100);
        int expectedResult = 1;
        int result = course.getAssignments().get(0).getScores().size();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void removeStudent_RemovesScores() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.removeStudent(student);
        int expectedResult = 0;
        int result = course.getAssignments().get(0).getScores().size();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcStudentsAverage() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        int expectedResult = 86;
        int result = course.calcStudentsAverage()[0];

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void generateScores() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.generateScores();
        int expectedResult = course.calcStudentsAverage()[0];
        int result = course.getFinalScores().get(0);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void displayScores() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        course.displayScores();
        System.setOut(originalOut);

        boolean expectedResult = true;
        boolean result = output.toString().contains("Artiom Simac");

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toSimplifiedString() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        String expectedResult = "Course{courseId='" + course.getCourseId() + "', courseName='Programming 1', credits=3.0, departmentName='Computer Science'}";
        String result = course.toSimplifiedString();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toString_InvalidWeights() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("artiom simac", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        boolean expectedResult = true;
        boolean result = course.toString().contains("not valid");

        Assertions.assertEquals(expectedResult, result);
    }
}