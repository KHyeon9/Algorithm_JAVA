import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ28702 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Set<String> set = Set.of(
            "Fizz", "Buzz", "FizzBuzz"
        );

        int num = 0;
        for (int i = 0; i < 3; i++) {
            String now =  br.readLine();

            if (!set.contains(now)) {
                num = Integer.parseInt(now) + (3 - i);
                break;
            }
        }

        if (num % 15 == 0) {
            System.out.println("FizzBuzz");
        } else if (num % 5 == 0) {
            System.out.println("Buzz");
        } else if (num % 3 == 0) {
            System.out.println("Fizz");
        } else {
            System.out.println(num);
        }
    }
}
