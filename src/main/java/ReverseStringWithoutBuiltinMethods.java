import java.util.Arrays;

public class ReverseStringWithoutBuiltinMethods {
    public static void main(String[] args) {
        String str = "Java 17";
        System.out.println(rerverString(str));
        System.out.println(rerverStringUsingArray(str));
    }

    public static String rerverString(String str) {
        char[] chars = str.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        while (start < end) {
            chars[start] = (char) (chars[start] ^ chars[end]);
            chars[end] = (char) (chars[start] ^ chars[end]);
            chars[start] = (char) (chars[start] ^ chars[end]);
            start++;
            end--;
        }
        return new String(chars);
    }

    public static String rerverStringUsingArray(String str) {
        char[] chars = str.toCharArray();
        for (int i = 0, j = chars.length - 1; i < j; i++, j--) {
            char t = chars[i];
            chars[i] = chars[j];
            chars[j] = t;
        }

        return new String(chars);
    }

}
