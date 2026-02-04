/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Method_overriding;

/**
 *
 * @author Fishinyx
 */
class Animal {
    void makeSound() {
        System.out.println("Make a sound");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meows meows");
    }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.makeSound();
    }
}

