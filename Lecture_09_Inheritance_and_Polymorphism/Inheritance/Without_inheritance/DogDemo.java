/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Inheritance.Without_inheritance;

/**
 *
 * @author Fishinyx
 */
class Dog {
    String dogID = "dog";
    String source = "VietNam";

    void makeSound() {
        System.out.println("Make a sound");
    }

    void guardHouse() {
        System.out.println("Guard the house");
    }
}

public class DogDemo {
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println("ID: " + dog.dogID);
        System.out.println("Source: " + dog.source);
        dog.makeSound();
        dog.guardHouse();
    }
}
