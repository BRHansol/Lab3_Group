package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import FizzRule;

class FizzRuleTest {

    @Test
    void matchesWhenNumberIs3() {
        assertTrue(FizzRule.matches(3));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 6, 9, 12, 15, 18, 21, 99})
    void matchesMultiplesOf3(int n) {
        assertTrue(FizzRule.matches(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 5, 7, 8, 10, 100})
    void doesNotMatchNonMultiplesOf3(int n) {
        assertFalse(FizzRule.matches(n));
    }
}