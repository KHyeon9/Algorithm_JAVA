public class LeetCode1880 {
    // Check if Word Equals Summation of Two Words
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int firstNum = conv(firstWord), secondNum = conv(secondWord);
        int targetNum = conv(targetWord);

        return firstNum +  secondNum == targetNum;
    }

    private int conv(String words) {
        int len = words.length();
        int convNum = 0;
        for (int i = 0; i < len; i++) {
            char ch = words.charAt(i);
            convNum += (int) (Math.pow(10, len - i - 1) * (ch - 'a'));
        }
        return  convNum;
    }
}

