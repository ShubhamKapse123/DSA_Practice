package org.example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindFirstNonRepeatChar {
    public static void main(String[] args) {
        String str="hello i am java developer";

       Map<String,Long> frequecyMap= Stream.of(str.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
     Optional<String> res=  frequecyMap.entrySet().stream()
               .filter(entry -> entry.getValue()==1)
               .map(Map.Entry::getKey)
               .findFirst();

     System.out.println(res.orElse("all are repeat char"));
    }
}
