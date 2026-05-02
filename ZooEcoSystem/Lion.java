package org.example.ZooEcoSystem;

public class Lion extends Mammal {
    public Lion(String name, int age) { super(name, age); }

    @Override
    public void eat() { System.out.println("Lion eats meat."); }
    @Override
    public void makeSound() { System.out.println("Lion roars!"); }
    @Override
    public void displayInformation() {
        System.out.println("Lion: " + name + ", Age: " + age);
    }
}