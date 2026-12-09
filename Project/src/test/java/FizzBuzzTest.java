import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    // ---------- ตัวเลขธรรมดา: แสดงเลขตามเดิม ----------
    @ParameterizedTest(name = "{0} -> \"{0}\"")
    @ValueSource(ints = {1, 2, 4, 7, 98})
    @DisplayName("Normal number returns itself")
    void normalNumberReturnsItself(int n) {
        assertEquals(String.valueOf(n), fizzBuzz.convert(n));
    }

    // ---------- Fizz (Woraprat): หาร 3 ลงตัว ----------
    @ParameterizedTest(name = "{0} -> Fizz")
    @ValueSource(ints = {3, 6, 9, 99})
    @DisplayName("Multiple of 3 returns Fizz")
    void multipleOfThreeReturnsFizz(int n) {
        assertEquals("Fizz", fizzBuzz.convert(n));
    }

    // ---------- Buzz (Netiphat): หาร 5 ลงตัว ----------
    @ParameterizedTest(name = "{0} -> Buzz")
    @ValueSource(ints = {5, 10, 20, 100})
    @DisplayName("Multiple of 5 returns Buzz")
    void multipleOfFiveReturnsBuzz(int n) {
        assertEquals("Buzz", fizzBuzz.convert(n));
    }

    // ---------- FizzBuzz (Arnat): หารทั้ง 3 และ 5 ลงตัว ----------
    @ParameterizedTest(name = "{0} -> FizzBuzz")
    @ValueSource(ints = {15, 30, 45, 90})
    @DisplayName("Multiple of 3 and 5 returns FizzBuzz")
    void multipleOfThreeAndFiveReturnsFizzBuzz(int n) {
        assertEquals("FizzBuzz", fizzBuzz.convert(n));
    }

    // ---------- การแสดงผล 1–100 (Woraprat) ----------
    @Test
    @DisplayName("Sequence 1-100 has 100 items")
    void sequenceHasHundredItems() {
        assertEquals(100, fizzBuzz.sequence(100).size());
    }

    @Test
    @DisplayName("Sequence starts correctly")
    void sequenceStartsCorrectly() {
        List<String> expected = List.of("1", "2", "Fizz", "4", "Buzz",
                "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz");
        assertEquals(expected, fizzBuzz.sequence(15));
    }
}