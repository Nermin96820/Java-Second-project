package org.example.Project2;

import java.util.ArrayList;
import java.util.List;

public class Task8 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Ahmed");
        names.add("Sara");
        names.add("Ali");
        names.add("Huda");
        names.add("Amira");
        names.add("Adam");
        names.add("Nermin");
        names.add("Asmaa");

        for (String name : names){
            if (name.toLowerCase().startsWith("a")){
                System.out.println(name);
            }

        }

    }
}
