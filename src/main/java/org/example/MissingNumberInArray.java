package org.example;

import java.util.Arrays;

public class MissingNumberInArray {
    public static void main(String[] args) {
        int[] arr= {6,3,2,5,1};
        System.out.println(missingNumOfArrayByMath(arr));
        System.out.print(missingNumOfArrayByBitwise(arr));
    }

    //by using xor
    private static int missingNumOfArrayByBitwise(int[] arr) {
        int xor=0;
        int xorArry=0;
        for(int i=1;i<=arr.length+1;i++){
          xor=xor^i;
        }
        for(int i=0;i<arr.length;i++){
            xorArry=xorArry^arr[i];
        }
        return xorArry^xor;
    }

    // by math formula
    public static int missingNumOfArrayByMath(int[] arr){
        int sum=0;
        int n= arr.length+1;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int actualSum = n*(n+1)/2;

        return actualSum-sum;
    }


}