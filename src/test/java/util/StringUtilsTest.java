package util;

import com.example.util.StringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    StringUtils utils = new StringUtils();

    @ParameterizedTest
    @CsvSource({
            "madam,true",
            "racecar,true",
            "hello,false",
            "'',true",
            "a,true"
    })
    void testIsPalindrome(String input, boolean expected) {
        assertEquals(expected, utils.isPalindrome(input));
    }

    @Test
    void testReverse() {
        assertEquals("cba", utils.reverse("abc"));
        assertEquals("", utils.reverse(""));
        assertNull(utils.reverse(null));
    }

    @Test
    void testIsBlank() {
        assertTrue(utils.isBlank(null));
        assertTrue(utils.isBlank(""));
        assertTrue(utils.isBlank("   "));
        assertFalse(utils.isBlank("abc"));
    }
}
