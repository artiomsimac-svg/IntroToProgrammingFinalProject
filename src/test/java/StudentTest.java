import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void constructor_IdFormat() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        boolean expectedResult = true;
        boolean result = student.getStudentId().matches("S\\d{6}");

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void constructor_TitleCase() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        String expectedResult = "Ethan Collins";
        String result = student.getStudentName();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void setStudentName() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.setStudentName("AVA HARRINGTON");
        String expectedResult = "Ava Harrington";
        String result = student.getStudentName();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerCourse() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        boolean expectedResult = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerCourse_AddsStudentToCourse() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        boolean expectedResult = true;
        boolean result = course.getRegisteredStudents().contains(student);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void registerCourse_Twice() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        boolean expectedResult = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void dropCourse() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        boolean expectedResult = true;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void dropCourse_RemovesStudentFromCourse() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        student.dropCourse(course);
        int expectedResult = 0;
        int result = course.getRegisteredStudents().size();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void dropCourse_NotRegistered() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        boolean expectedResult = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toSimplifiedString() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        String expectedResult = "Student{studentId='" + student.getStudentId() + "', studentName='Ethan Collins', departmentName='Computer Science'}";
        String result = student.toSimplifiedString();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toString_ContainsCourse() {
        Department department = new Department("computer science");
        Address address = new Address(12, "main street", "montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("programming 1", 3, department);
        student.registerCourse(course);
        boolean expectedResult = true;
        boolean result = student.toString().contains(course.getCourseId());

        Assertions.assertEquals(expectedResult, result);
    }
}

