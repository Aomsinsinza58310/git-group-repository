import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    
    public String convert(int n) {
        // TODO Arnat:    FizzBuzz (หาร 3 และ 5 ลงตัว)
        
        if (n % 3 == 0) {
            return "Fizz";
        }
        // TODO Netiphat: Buzz (หาร 5 ลงตัว)
        return String.valueOf(n);
    }

   
    public List<String> sequence(int n) {
       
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