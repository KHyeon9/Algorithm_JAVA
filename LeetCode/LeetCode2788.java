import java.util.ArrayList;
import java.util.List;

public class LeetCode2788 {
    // Split Strings by Separator
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> res = new ArrayList<>();

        for (String word : words) {
            for (String s : word.split(String.valueOf(separator))) {
                if (!s.isEmpty()) {
                    res.add(s);
                }
            }
        }
        return res;
    }
}

