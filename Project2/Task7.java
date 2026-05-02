package org.example.Project2;

public class Task7 {
    public static void main(String[] args) {
        String str = "Hello, World!";
        String[]words = str.split("[\\s\\p{Punct}]"+" ");
        int count = words.length;
        System.out.println("words count is: " + count);

    }
}
