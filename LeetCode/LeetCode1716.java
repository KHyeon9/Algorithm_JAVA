public class LeetCode1716 {
    // Calculate Money in Leetcode Bank
    public int totalMoney(int n) {
        int money = 0, base = 0, cur = 0;
        for (int i = 0; i < n; i++) {
            if (i % 7 == 0) {
                base++;
                cur = base;
            }
            money += cur;
            cur++;
        }
        return money;
    }
}

