public class LeetCode1957 {
    // Delete Characters to Make Fancy String
    public String makeFancyString(String s) {
        StringBuilder sb = new StringBuilder();
        char prev = 0;
        int cnt = 0;

        for (char c : s.toCharArray()) {
            if (c != prev) {
                prev = c;
                cnt = 1;
                sb.append(c);
            } else {
                cnt++;
                if (cnt <= 2) {
                    sb.append(c);
                }
            }
        }
        return sb.toString();
    }
}

