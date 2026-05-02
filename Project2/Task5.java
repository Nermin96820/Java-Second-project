package org.example.Project2;

public class Task5 {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        char[]charArray1 = s1.toCharArray();
        char[]charArray2 = s2.toCharArray();
        java.util.Arrays.sort(charArray1);
        java.util.Arrays.sort(charArray2);
        boolean isAnagram = java.util.Arrays.equals(charArray1,charArray2);
        System.out.println("Are anagram ?" + isAnagram);


    }
}
