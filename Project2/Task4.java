package org.example.Project2;

public class Task4 {
    public static void main(String[] args) {
        String word = "madam";
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        String reversed = sb.toString();
        boolean isPalindrome = word.equalsIgnoreCase(reversed);
        System.out.println(isPalindrome);

    }
}
