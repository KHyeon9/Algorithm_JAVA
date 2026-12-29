import java.io.*;
import java.util.*;

public class BOJ1141 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase =  Integer.parseInt(br.readLine());

        Set<String> set = new HashSet<>();
        for (int i = 0; i < testCase; i++) {
            set.add(br.readLine());
        }
        String[] strings = set.toArray(new String[0]);
        Arrays.sort(strings, Comparator.comparingInt(String::length));
        int cnt = 0;
        for (int i = 0; i < strings.length; i++) {
            boolean isPrefix =  false;
            for (int j = i + 1; j < strings.length; j++) {
                if (strings[j].startsWith(strings[i])) {
                   isPrefix = true;
                   break;
                }
            }
            if (!isPrefix) {
                cnt++;
            }
        }
        System.out.println(cnt);

        br.close();
    }
}