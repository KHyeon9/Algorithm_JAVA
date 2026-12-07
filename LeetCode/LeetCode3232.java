public class LeetCode3232 {
    // Find if Digit Game Can Be Won
    public boolean canAliceWin(int[] nums) {
        int sum1 = 0, sum2 = 0;

        for (int num : nums) {
            if (num < 10) {
                sum1 += num;
            } else {
                sum2 += num;
            }
        }

        return sum1 != sum2;
    }
}

