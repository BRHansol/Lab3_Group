package test;
import main.BuzzRule;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BuzzRuleTest {
    
    @Test
    @DisplayName("ควรคืนค่า Buzz เมื่อตัวเลขหารด้วย 5 ลงตัว")
    public void shouldReturnBuzzWhenDivisibleBy5() {
        BuzzRule rule = new BuzzRule();
        assertEquals("Buzz", rule.apply(5));
        assertEquals("Buzz", rule.apply(10));
        assertEquals("Buzz", rule.apply(20));
        assertEquals("Buzz", rule.apply(100));
    }

    @Test
    @DisplayName("ควรคืนค่าว่างเมื่อตัวเลขหารด้วย 5 ไม่ลงตัว")
    public void shouldReturnEmptyWhenNotDivisibleBy5() {
        BuzzRule rule = new BuzzRule();
        assertEquals("", rule.apply(1));
        assertEquals("", rule.apply(3));
        assertEquals("", rule.apply(7));
        assertEquals("", rule.apply(98));
    }
}
