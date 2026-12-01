public class LeetCode2138 {
    // Divide a String Into Groups of Size k
    public String[] divideString(String s, int k, char fill) {
        int len = s.length();
        int size = (len / k) + (len % k == 0 ? 0 : 1);
        String[] ans = new String[size];

        int idx = 0;
        StringBuilder curString = new StringBuilder();
        for (int i = 0; i < s.length(); i += k) {
            ans[idx++] = s.substring(0, i);
        }

        if (len % k != 0) {
            ans[idx] = s.substring(0, len % k) + String.valueOf(fill).repeat(k - (len % k));
        }
        return ans;
    }
}

