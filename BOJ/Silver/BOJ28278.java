import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class BOJ28278 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Deque<Integer> stack = new ArrayDeque<>();

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());
            
            if (cmd == 1) {
                stack.addLast(Integer.parseInt(st.nextToken()));
            } else if (cmd == 2) {
                System.out.println(stack.isEmpty() ? -1 : stack.pollLast());
            } else if (cmd == 3) {
                System.out.println(stack.size());
            } else if (cmd == 4) {
                System.out.println(stack.isEmpty() ? 1 : 0);
            } else {
                System.out.println(stack.isEmpty() ? -1 : stack.peekLast());
            }
        }
    }
}
