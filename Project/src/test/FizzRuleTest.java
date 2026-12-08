package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import main.FizzRule;

class FizzRuleTest {
    @Test
    void multipleOf3ReturnsFizz() {
        assertEquals("Fizz", FizzRule.apply(3));
        assertEquals("Fizz", FizzRule.apply(9));
        assertEquals("Fizz", FizzRule.apply(99));
    }

    @Test
    void nonMultipleOf3ReturnsNull() {
        assertNull(FizzRule.apply(1));
        assertNull(FizzRule.apply(10));
        assertNull(FizzRule.apply(100));
    }
}