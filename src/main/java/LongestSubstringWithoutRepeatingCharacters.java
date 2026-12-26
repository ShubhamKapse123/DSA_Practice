import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(longestSubString(s));
    }

    public static int longestSubString(String str) {
        Set<Character> window = new HashSet<>();
        int end = 0;
        int maxLen = 0;
        for (int start = 0; start < str.length(); start++) {
            char currentChar = str.charAt(start);
            if (window.contains(currentChar)) {
                window.remove(end);
                end++;
            }
            window.add(currentChar);
            maxLen = Math.max(maxLen, start - end + 1);
        }
        return maxLen;
    }
}
