package org.example;

import java.util.Arrays;

public class MoveZeroToEnd {
    public static void main(String[] args) {
        int[] arr= {0,4,5,0,3,0,4,0,0,6,0,7};

        int index=0;
        for(int i: arr){
            if(i!=0){
                arr[index++]=i;
            }
        }

        while (arr.length>index){
            arr[index++]=0;
        }

        System.out.println(Arrays.toString(arr));
    }
}

