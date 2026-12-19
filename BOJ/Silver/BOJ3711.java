import java.io.*;
import java.util.*;

public class BOJ3711 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int range = 1000000;
        int testCase = Integer.parseInt(br.readLine());

        for (int i = 0; i < testCase; i++) {
            int studentCnt = Integer.parseInt(br.readLine());
            int[] students = new int[studentCnt];
            for (int j = 0; j < studentCnt; j++) {
                students[j] = Integer.parseInt(br.readLine());
            }

            int res = -1;
            Set<Integer> set = new HashSet<>();

            for (int j = 1; j < range; j++) {
                boolean flag = true;
                set.clear();
                for (int k = 0; k < studentCnt; k++) {
                    int remain = students[k] % j;
                    if (set.contains(remain)) {
                        flag = false;
                        break;
                    }
                    set.add(remain);
                }
                if (flag) {
                    res = j;
                    break;
                }
            }
            System.out.println(res);
        }
    }
}