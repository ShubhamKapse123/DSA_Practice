

public class CountVowelsAndConsonants {
    public static void main(String[] args) {
        String s = "Hello World! 123";
        int vowelsCount = 0;
        int consonantsCount = 0;
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowelsCount++;
                } else {
                    consonantsCount++;
                }
            }
        }
        System.out.printf("Vowels = %d, Consonants = %d", vowelsCount, consonantsCount);
    }
}
