import java.io.*;
import java.util.*;

public class BOJ2930 {
    static char[] rsp = {'R', 'S', 'P'};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int roundCnt = Integer.parseInt(br.readLine());
        String sanggeun =  br.readLine();

        int friendCnt = Integer.parseInt(br.readLine());
        String[] friends = new String[friendCnt];

        for(int i = 0; i < friendCnt; i++){
            friends[i] = br.readLine();
        }

        int nowScore = 0, bestScore = 0;

        for (int i = 0; i < roundCnt; i++) {
            for (int j = 0; j < friendCnt; j++) {
                nowScore += getRoundScore(sanggeun.charAt(i), friends[j].charAt(i));
            }

            int nowBestScore = 0;
            for (char c : rsp) {
                int curScore = 0;
                for (int k = 0; k < friendCnt; k++) {
                    curScore += getRoundScore(c, friends[k].charAt(i));
                }
                nowBestScore = Math.max(nowBestScore, curScore);
            }
            bestScore += nowBestScore;
        }
        System.out.println(nowScore);
        System.out.println(bestScore);

        br.close();
    }

    private static int getRoundScore(char sanggeun, char friend){
        if(sanggeun == friend) return 1;

        if (
            sanggeun == 'S' && friend == 'P' ||
            sanggeun == 'P' && friend == 'R' ||
            sanggeun == 'R' && friend == 'S'
        ) return 2;

        return 0;
    }
}