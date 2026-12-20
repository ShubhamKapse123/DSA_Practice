package org.example;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AnagramCheck {
    public static void main(String[] args) {
        System.out.println(isAnagramStream("anagram", "nagaram"));
        System.out.println(isAnagramArrays("anagram", "naiaram"));
    }

    public static boolean isAnagramStream(String a, String b) {
        String first = Stream.of(a.toLowerCase().split("")).sorted().collect(Collectors.joining());
        String sec = Stream.of(b.toLowerCase().split("")).sorted().collect(Collectors.joining());
        return first.equals(sec);
    }

    public static boolean isAnagramArrays(String a, String b) {
        char [] first= a.toLowerCase().toCharArray(),sec=b.toLowerCase().toCharArray();
        Arrays.sort(first);
        Arrays.sort(sec);
        return Arrays.equals(first,sec);
    }
}
