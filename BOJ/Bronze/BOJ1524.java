import java.io.*;
import java.util.*;

public class BOJ1524 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testCase = Integer.parseInt(br.readLine());

        for (int i = 0; i < testCase; i++) {
            br.readLine();
            StringTokenizer st = new StringTokenizer(br.readLine());;
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            List<Integer> sejun =  new ArrayList<>();
            List<Integer> sebi = new ArrayList<>();

            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                sejun.add(Integer.parseInt(st.nextToken()));
            }

            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                sebi.add(Integer.parseInt(st.nextToken()));
            }

            sejun.sort(Comparator.naturalOrder());
            sebi.sort(Comparator.naturalOrder());

            int sejunIdx = 0, sebiIdx = 0;

            while (sejunIdx < sejun.size() &&  sebiIdx < sebi.size()) {
                if (sejun.get(sejunIdx).equals(sebi.get(sebiIdx))) {
                    sebiIdx++;
                    continue;
                }

                if (sejun.get(sejunIdx) > sebi.get(sebiIdx)) {
                    sebiIdx++;
                } else if  (sejun.get(sejunIdx) < sebi.get(sebiIdx)) {
                    sejunIdx++;
                }
            }

            if (sejunIdx == sejun.size() && sebiIdx == sebi.size()) {
                System.out.println("C");
            } else if (sebiIdx == sebi.size()) {
                System.out.println("S");
            } else {
                System.out.println("B");
            }
        }

        br.close();
    }
}