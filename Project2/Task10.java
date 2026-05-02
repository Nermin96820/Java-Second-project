package org.example.Project2;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Task10 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Ahmed");
        names.add("Sara");
        names.add("Ahmed");
        names.add("Ali");
        names.add("Sara");
        names.add("Mohamed");
        names.add("Ahmed");
        Set<String> set = new LinkedHashSet<>(names);
        List<String> cleanNames = new ArrayList<>(set);
        System.out.println("List after remove Dublicates : " + cleanNames);

    }
}
