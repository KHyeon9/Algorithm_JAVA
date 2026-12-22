import java.io.*;
import java.util.StringTokenizer;

public class BOJ35409 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        System.out.println(isOk(h,m) ? "Yes" : "No");
    }

    private static boolean isOk(int h, int m) {
        int curTot = h * 60 + m;
        return (390 <= curTot && curTot <= 540)
                || (590 <= curTot && curTot <= 600)
                || (650 <= curTot && curTot <= 660)
                || (710 <= curTot && curTot <= 720)
                || (770 <= curTot && curTot <= 830)
                || (880 <= curTot && curTot <= 890)
                || (940 <= curTot && curTot <= 950)
                || (1000 <= curTot && curTot <= 1370);
    }
}