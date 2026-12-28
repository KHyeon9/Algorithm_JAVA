import java.io.*;
import java.util.*;

public class BOJ2456 {
    static class CandidateInfo {
        int num;
        int totalScore = 0;
        int[] scoreCnt;

        public CandidateInfo(int num) {
            this.num = num;
            this.scoreCnt = new int[4];
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase =  Integer.parseInt(br.readLine());

        CandidateInfo[] candidates  = {
                new CandidateInfo(1),
                new CandidateInfo(2),
                new CandidateInfo(3)
        };

        for (int i = 0; i < testCase; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] scores = {
                Integer.parseInt(st.nextToken()),
                Integer.parseInt(st.nextToken()),
                Integer.parseInt(st.nextToken())
            };

            for (int j = 0; j < 3; j++) {
                candidates[j].totalScore += scores[j];
                candidates[j].scoreCnt[scores[j]]++;
            }
        }

        Arrays.sort(candidates, (a, b) -> {
            if (a.totalScore != b.totalScore) {
                return b.totalScore - a.totalScore;
            }
            if (a.scoreCnt[3] != b.scoreCnt[3]) {
                return b.scoreCnt[3] - a.scoreCnt[3];
            }
            return b.scoreCnt[2] - a.scoreCnt[2];
        });

        if (isTie(candidates)) {
            System.out.println(0 + " " + candidates[0].totalScore);
        } else {
            System.out.println(candidates[0].num + " " + candidates[0].totalScore);
        }

        br.close();
    }

    private static boolean isTie(CandidateInfo[] candidates) {
        return candidates[0].totalScore == candidates[1].totalScore
                && candidates[0].scoreCnt[3] == candidates[1].scoreCnt[3]
                && candidates[0].scoreCnt[2] == candidates[1].scoreCnt[2];
    }
}