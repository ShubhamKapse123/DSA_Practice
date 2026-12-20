package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(findTwoSum(nums, target)));
    }

    public static int[] findTwoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            /*we need to find the missing values that already present in array
             and return there index
             */
            int missOne = target - nums[i];
            if (map.containsKey(missOne)) {
                return new int[]{map.get(missOne), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
