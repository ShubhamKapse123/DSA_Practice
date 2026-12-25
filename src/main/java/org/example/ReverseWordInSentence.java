package org.example;


public class ReverseWordInSentence {
    public static void main(String[] args) {
        String str = "the sky is blue";
        System.out.println(usingArray(str));
    }

    public static String usingArray(String str) {
        String[] ch = str.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = ch.length - 1; i >= 0; i--) {
            result.append(ch[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        return result.toString();
    }


}
