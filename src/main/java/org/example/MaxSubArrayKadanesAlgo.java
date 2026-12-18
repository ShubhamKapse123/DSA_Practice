package org.example;

import java.util.Arrays;
import java.util.Optional;

public class MaxSubArrayKadanesAlgo {
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        //first find the maxSum of sub array start initialization with 0th index
        int maxSum = nums[0], currentSum = nums[0];
        //for finding the sub array star and end index/ tempStar for new sub array start index if previous have less sum
        int startInx = 0, endInx = 0, tempStar = 0;


        for (int i = 0; i < nums.length; i++) {
            /*find the sub array and checking and set currentSum if nums[i] is single is greater
             we start new sub array*/
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStar = i;
            } else {
                currentSum += nums[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                startInx = tempStar;
                endInx = i;
            }
        }

        System.out.println(maxSum);
        int[] finalArr = Arrays.copyOfRange(nums, startInx, endInx + 1);
        System.out.println(Arrays.toString(finalArr));
    }
}
