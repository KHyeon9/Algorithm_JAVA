import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class BOJ28279 {
    static Deque<Integer> deq = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            switch (st.nextToken()) {
                case "1":
                    deq.addFirst(Integer.parseInt(st.nextToken()));
                    break;
                case "2":
                    deq.addLast(Integer.parseInt(st.nextToken()));
                    break;
                case "3":
                    System.out.println(deq.isEmpty() ? -1 : deq.pollFirst());
                    break;
                case "4":
                    System.out.println(deq.isEmpty() ? -1 : deq.pollLast());
                    break;
                case "5":
                    System.out.println(deq.size());
                    break;
                case "6":
                    System.out.println(deq.isEmpty() ? 1 : 0);
                    break;
                case "7":
                    System.out.println(deq.isEmpty() ? -1 : deq.peekFirst());
                    break;
                default:
                    System.out.println(deq.isEmpty() ? -1 : deq.peekLast());
                    break;
            }
        }
    }
}
