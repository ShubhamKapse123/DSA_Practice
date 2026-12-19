package org.example;

import java.util.Locale;

public class StringIsPalindrome {

    public static void main(String[] args) {
        System.out.println(isPalindromeReverString("Racecar"));
        System.out.println(isPalindromeUsingTwoPointer("Racecar"));
    }

    public static boolean isPalindromeReverString(String str){
        String rever=new StringBuilder(str.toLowerCase(Locale.ROOT)).reverse().toString();
        return str.toLowerCase(Locale.ROOT).equals(rever);
    }

    public static boolean isPalindromeUsingTwoPointer(String str){
        int start=0,end=str.length()-1;
        while (start<end){
            if(str.toLowerCase().charAt(start++)!=str.toLowerCase().charAt(end--)) return false;
        }
        return true;
    }


}
