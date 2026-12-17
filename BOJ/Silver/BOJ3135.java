import java.io.*;
import java.util.*;

public class BOJ3135 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int nowGap = Math.abs(a - b);
        int isMove = 0;

        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(br.readLine());
            int curGap = Math.abs(b - num);

            if (curGap < nowGap) {
                nowGap = curGap;
                a = num;
                isMove = 1;
            }
        }
        System.out.println(Math.abs(a - b) + isMove);
    }
}