import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FizzBuzzRuleTest {

    @Test
    @DisplayName("ควรคืนค่า FizzBuzz เมื่อหารด้วย 3 และ 5 ลงตัว")
    public void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzzRule.convert(15));
        assertEquals("FizzBuzz", FizzBuzzRule.convert(30));
        assertEquals("FizzBuzz", FizzBuzzRule.convert(45));
        assertEquals("FizzBuzz", FizzBuzzRule.convert(90));
    }

    @Test
    @DisplayName("ควรคืนค่า Fizz เมื่อหารด้วย 3 ลงตัวอย่างเดียว")
    public void testFizz() {
        assertEquals("Fizz", FizzBuzzRule.convert(3));
        assertEquals("Fizz", FizzBuzzRule.convert(9));
        assertEquals("Fizz", FizzBuzzRule.convert(99));
    }

    @Test
    @DisplayName("ควรคืนค่า Buzz เมื่อหารด้วย 5 ลงตัวอย่างเดียว")
    public void testBuzz() {
        assertEquals("Buzz", FizzBuzzRule.convert(5));
        assertEquals("Buzz", FizzBuzzRule.convert(20));
        assertEquals("Buzz", FizzBuzzRule.convert(100));
    }

    @Test
    @DisplayName("ควรคืนค่าตัวเลขเดิมเมื่อหารด้วย 3 และ 5 ไม่ลงตัว")
    public void testNormalNumber() {
        assertEquals("1", FizzBuzzRule.convert(1));
        assertEquals("2", FizzBuzzRule.convert(2));
        assertEquals("7", FizzBuzzRule.convert(7));
        assertEquals("98", FizzBuzzRule.convert(98));
    }
}