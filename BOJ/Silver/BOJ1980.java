import java.io.*;
import java.util.StringTokenizer;

public class BOJ1980 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int time = Integer.parseInt(st.nextToken());

        if (n > m) {
            int temp = n;
            n = m;
            m = temp;
        }

        int loop = time / n;
        int maxCnt = 0, minCola = time;

        for (int i = 0; i <= loop; i++) {
            int remain = time - (i * n);
            int cnt = i + remain / m;
            int cola = remain % m;

            if (cola < minCola || (cola == minCola && cnt > maxCnt)) {
                maxCnt = cnt;
                minCola = cola;
            }
        }
        System.out.println(maxCnt + " " + minCola);
    }
}