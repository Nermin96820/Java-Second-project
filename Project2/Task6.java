package org.example.Project2;

public class Task6 {
    public static void main(String[] args) {
        String str = "documentation";
        int vowels = 0 ;
        for (int i = 0; i <str.length() ; i++) {
            char c = str.charAt(i);

            if ("aeiou".contains(String.copyValueOf(new char[]{c}))){
                vowels++;
            }
        }
        System.out.println("Vowels count is : " + vowels);

    }
}
