public class LeetCode3210 {
    // Find the Encrypted String
    public String getEncryptedString(String s, int k) {
        StringBuilder ans = new StringBuilder();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[(i + k) % chars.length];
            ans.append(c);
        }
        return ans.toString();
    }
}

