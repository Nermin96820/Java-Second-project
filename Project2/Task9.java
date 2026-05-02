package org.example.Project2;

import java.util.HashMap;
import java.util.Map;

public class Task9 {
    public static void main(String[] args) {
        String str = "abracadabra";
        Map<Character, Integer> charCount = new HashMap<>();
        for (char c : str.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c,0) + 1);
        }
        for (char c : str.toCharArray()) {
            if (charCount.get(c) == 1) {
                System.out.println("First non repeated char is : " + c);
                break;
            }

        }
    }
}