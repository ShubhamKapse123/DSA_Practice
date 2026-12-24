package org.example;

import java.util.function.Function;
import java.util.stream.Collectors;

public class CheckEqualCharacterFrequencies {
    public static void main(String[] args) {
        String str = "abacbc";
        System.out.println(checkCharFrequenciesUsingStream(str));
        System.out.println(checkCharFrequenciesUsingArray(str));

    }

    public static boolean checkCharFrequenciesUsingStream(String str) {
        if (str.isBlank()) return false;
        return str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().map(enter -> enter.getValue()).distinct().count() == 1;
    }

    public static boolean checkCharFrequenciesUsingArray(String str) {
        int[] freq = new int[26];
        int target = 0;

        for (char c : str.toCharArray()) {
            freq[c - 'a']++;
        }

        for (int i : freq) {
            if (i == 0) continue;
            if (target == 0) {
                target = i;
            } else if (target != i) {
                return false;
            }
        }
        return true;
    }
}


