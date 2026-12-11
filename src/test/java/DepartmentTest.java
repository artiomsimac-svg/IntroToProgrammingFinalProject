import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void isDepartmentNameValid() {
        String departmentName = "Computer Science";
        boolean expectedResult = true;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_ContainsDigit() {
        String departmentName = "Computer Science11";
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_ContainsSymbol() {
        String departmentName = "Computer Science!!";
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_EmptyString() {
        String departmentName = "";
        boolean expectedResult = true;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expectedResult, result);
    }
}
