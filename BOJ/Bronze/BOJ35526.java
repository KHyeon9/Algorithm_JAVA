import java.io.*;
import java.util.*;

public class BOJ35526 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int dist = Integer.parseInt(st.nextToken());
        int minute = Integer.parseInt(st.nextToken());
        int speed = Integer.parseInt(st.nextToken());

        int remainTime = 60 - minute;

        System.out.println(
                (long) dist < (long) speed * remainTime ? "run" : "late"
        );

        br.close();
    }
}