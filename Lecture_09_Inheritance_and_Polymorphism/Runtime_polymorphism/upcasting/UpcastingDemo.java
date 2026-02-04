/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Runtime_polymorphism.upcasting;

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
    void makeSound() {
        System.out.println("Barks barks");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Meo meo");
    }
}

public class UpcastingDemo {
    public static void main(String[] args) {
        Animal[] animals = {
                new Dog(),
                new Cat(),
                new Dog()
        };

        for (Animal a : animals) {
            a.makeSound();
        }
    }
}

