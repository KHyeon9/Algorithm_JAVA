import java.io.*;
import java.util.*;

public class BOJ3969 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase =  Integer.parseInt(br.readLine());

        String[] strings = new String[testCase];
        for (int i = 0; i < testCase; i++) {
            String line =  br.readLine();

            int[] freq = new int[26];
            for (char c : line.toCharArray()) {
                if (c == ' ') continue;
                int idx = c - 'A';
                freq[idx]++;
            }

            int maxCnt = getMaxCnt(freq);
            List<Character> maxAlpaArr = getMaxCntAlpa(freq, maxCnt);

            if (maxAlpaArr.size() != 1) {
                System.out.println("NOT POSSIBLE");
                continue;
            }

            int maxIdx = (maxAlpaArr.get(0) - 'A');
            int eIdx = 4;
            int d = (maxIdx - eIdx + 26) % 26;

            StringBuilder plain = new  StringBuilder();
            plain.append(d).append(" ");
            for (char c : line.toCharArray()) {
                if (c == ' ') {
                    plain.append(c);
                } else {
                    int cIdx = c - 'A';
                    int pIdx = (cIdx - d + 26) % 26;
                    plain.append((char)(pIdx + 'A'));
                }
            }
            System.out.println(plain);
        }

        br.close();
    }

    private static int getMaxCnt(int[] freq) {
        int maxCnt = 0;

        for (int i = 0; i < freq.length; i++) {
            if(maxCnt < freq[i]){
                maxCnt = freq[i];
            }
        }
        return maxCnt;
    }

    private static List<Character>  getMaxCntAlpa(int[] freq, int maxCnt) {
        List<Character> list = new ArrayList<>();
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == maxCnt) {
                list.add((char)(i + 'A'));
            }
        }
        return list;
    }
}