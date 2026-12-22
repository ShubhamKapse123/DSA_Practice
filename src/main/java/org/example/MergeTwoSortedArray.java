package org.example;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoSortedArray {
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 7}, nums2 = {2, 4, 6, 8};
        System.out.println(Arrays.toString(usingStream(nums1, nums2)));
        System.out.println(Arrays.toString(usingArray(nums1, nums2)));
    }

    public static int[] usingStream(int[] arr1, int[] arr2) {
        int[] nums = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).sorted().toArray();
        return nums;
    }

    public static int[] usingArray(int[] arr1, int[] arr2) {
        //using two pointer approach each pointer belong to each array(m+n)
        int i = 0;
        int j = 0;
        int[] result = new int[arr1.length + arr2.length];
        int ind = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                result[ind++] = arr1[i++];
            } else {
                result[ind++] = arr2[j++];
            }
        }

        //this will loop for remaking element that not cover in upper loop
        while (i < arr1.length) {
            result[ind++] = arr1[i++];
        }
        while (j < arr1.length) {
            result[ind++] = arr2[j++];
        }
        return result;
    }
}
