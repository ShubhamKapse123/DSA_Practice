package org.example;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateCharPreserveOrder {
    public static void main(String[] args) {
        String str= "See Beyond Rise Above";
        System.out.println(usingSet(str));
        System.out.println(usingStream(str));
    }

    public static String usingStream(String str){
        return str.chars().distinct().mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining());
    }

    public static String usingSet(String str){
        Set<String> set= new LinkedHashSet<>();
        for(char c:str.toCharArray()){
            set.add(String.valueOf(c));
        }
        return set.toString();
    }
}
