package org.example.Project2;

public class Task2 {
    public static void main(String[] args) {
        String str = "Hello 123 World!";
        int count =0;
        for (int i = 0; i < str.length() ; i++) {
            if (Character.isLetter(str.charAt(i))){
                count++;
            }

        }
        System.out.println("Alpha character count is : " + count);
    }
}
