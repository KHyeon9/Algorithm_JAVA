public class LeetCode1837 {
    // Sum of Digits in Base K
    public int sumBase(int n, int k) {
        String conv = Integer.toString(n, k);
        int res = 0;
        for (char c : conv.toCharArray()) {
            res += c - '0';
        }
        return res;
    }
}

