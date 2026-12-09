import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    /** แปลงตัวเลข 1 ตัวเป็นข้อความตามกฎ FizzBuzz */
    public String convert(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }
        // TODO Woraprat: Fizz (หาร 3 ลงตัว)
        if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

    /** สร้างผลลัพธ์ตั้งแต่ 1 ถึง n */
    public List<String> sequence(int n) {
        // TODO Woraprat: วนลูป 1..n แล้วเรียก convert()
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();
        fizzBuzz.sequence(100).forEach(System.out::println);
    }
}