/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Runtime_polymorphism.basic;

/**
 *
 * @author Fishinyx
 */
class Animal {
    void makeSound() {
        System.out.println("Make a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Barks barks");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meows meows");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        Animal a2 = new Dog();
        Animal a3 = new Cat();

        a1.makeSound();
        a2.makeSound();
        a3.makeSound();
    }
}

