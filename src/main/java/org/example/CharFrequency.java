package org.example;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CharFrequency {
    public static void main(String[] args) {
        String str = "Got it my bro";
        usingMap(str);
        usingStream(str);

    }

    public static void usingStream(String str) {
        //using stream
        Map<Character,Long> map=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(map);
    }

    public static void usingMap(String str) {
        Map<Character, Integer> map = new HashMap<>();
        //using map
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);
    }
}
