import java.io.*;
import java.util.*;

public class BOJ5344 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase =  Integer.parseInt(br.readLine());

        for (int i = 0; i < testCase; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int num1 = Integer.parseInt(st.nextToken());
            int num2 = Integer.parseInt(st.nextToken());

            if (num1 < num2){
                int temp = num1;
                num1 = num2;
                num2 = temp;
            }

            System.out.println(getGcd(num1, num2));
        }

        br.close();
    }

    private static int getGcd (int num1, int num2){
        if (num2 == 0) return num1;
        return getGcd(num2, num1 % num2);
    }
}