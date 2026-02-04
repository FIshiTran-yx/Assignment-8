/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Inheritance.with_inheritance;

/**
 *
 * @author Fishinyx
 */
class Animal {
    String source = "VietNam";

    void makeSound() {
        System.out.println("Make a sound");
    }
}

class Cat extends Animal {
    String catID = "cat";

    void catchMouse() {
        System.out.println("Catch the mouse");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.makeSound();
        System.out.println("Cat ID: " + cat.catID);
        cat.catchMouse();
    }
}

