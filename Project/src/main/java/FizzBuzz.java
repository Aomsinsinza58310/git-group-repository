import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    /** แปลงตัวเลข 1 ตัวเป็นข้อความตามกฎ FizzBuzz */
    public String convert(int n) {
        // TODO Arnat:    FizzBuzz (หาร 3 และ 5 ลงตัว)
        // Woraprat: Fizz (หาร 3 ลงตัว)
        if (n % 3 == 0) {
            return "Fizz";
        }
        // TODO Netiphat: Buzz (หาร 5 ลงตัว)
        return String.valueOf(n);
    }

    /** สร้างผลลัพธ์ตั้งแต่ 1 ถึง n */
    public List<String> sequence(int n) {
        // Woraprat: วนลูป 1..n แล้วเรียก convert()
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            result.add(convert(i));
        }
        return result;
    }

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();
        fizzBuzz.sequence(100).forEach(System.out::println);
    }
}