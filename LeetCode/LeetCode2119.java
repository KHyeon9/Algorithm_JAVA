public class LeetCode2119 {
    // A Number After a Double Reversal
    public boolean isSameAfterReversals(int num) {
        StringBuilder sbReverse =
                new StringBuilder(String.valueOf(num)).reverse();
        int convNum = Integer.parseInt(sbReverse.toString());
        sbReverse =
                new StringBuilder(String.valueOf(convNum)).reverse();
        int reverseNum = Integer.parseInt(sbReverse.toString());

        return num == reverseNum;
    }
}

