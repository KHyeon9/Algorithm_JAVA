import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class LeetCode1046 {
    // Last Stone Weight
    public int lastStoneWeight(int[] stones) {
        Arrays.sort(stones);
        PriorityQueue<Integer> pq =
                new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) pq.add(stone);

        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();

            int gap = Math.abs(a - b);
            pq.add(gap);
        }
        return !pq.isEmpty() ? pq.poll() : 0;
    }
}

