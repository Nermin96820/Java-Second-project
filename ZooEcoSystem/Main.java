package org.example.ZooEcoSystem;

public class Main {
    public static void main(String[] args) {
        Animal myLion = new Lion("Simba", 5);
        myLion.eat();
        myLion.makeSound();
        myLion.displayInformation();

        Registration user = new Registration();
        user.setEmail("ahmed@yahoo.com");
        user.setUserName("ahmed");
        user.setPassword("secret123");
    }
}