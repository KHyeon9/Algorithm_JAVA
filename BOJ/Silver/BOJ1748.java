import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ1748 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

       int n =  Integer.parseInt(br.readLine());
       int len = 0;

       for(int i = 1; i <= n; i++){
           len += calcLength(i);
       }
       System.out.println(len);
    }

    private static int calcLength(int n){
        int len = 0;
        while(n > 0){
            len++;
            n /= 10;
        }
        return len;
    }
}
