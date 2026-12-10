import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    @Test
    void toTitleCase() {
        String name = "yi wang";
        String expectedResult = "Yi Wang";
        String result = Util.toTitleCase(name);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_EmptyString() {
        String name = "";
        String expectedResult = "";
        String result = Util.toTitleCase(name);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_ManyWords() {
        String name = "computer science and math";
        String expectedResult = "Computer Science And Math";
        String result = Util.toTitleCase(name);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_AllCaps() {
        String name = "YI WANG";
        String expectedResult = "Yi Wang";
        String result = Util.toTitleCase(name);

        Assertions.assertEquals(expectedResult, result);
    }
}


