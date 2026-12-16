package org.example;


import java.util.*;

public class Top_K_FrequentElements {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (Integer i : nums) {
            freq.merge(i, 1, Integer::sum);
        }

//        return freq.entrySet().stream().
//                sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
//                .limit(k)
//                .mapToInt(Map.Entry::getKey)
//                .toArray();
//    }

        //store the frequency in bucket as index
        List<Integer>[] bucket = new List[nums.length + 1];
        for (var e : freq.entrySet()) {
            int f = e.getValue();
            //this is for first list create
            if (bucket[f] == null) bucket[f] = new ArrayList<>();
            //why list because there is change two number have same frequency duplication allow
            bucket[f].add(e.getKey());
        }


        int[] result = new int[k];
        int count = 0;
        //rever looping because the last element first
        for (int f = bucket.length - 1; f > 0 && count < k; f--) {
            if (bucket[f] == null) continue;
            for (int num : bucket[f]) {
                if (count < k) result[count++] = num;
            }
        }

        return result;
    }

}
