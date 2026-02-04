/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Inheritance.Without_inheritance;

/**
 *
 * @author Fishinyx
 */
class Cat {
    String catID = "cat";
    String source = "VietNam";

    void makeSound() {
        System.out.println("Make a sound");
    }

    void catchMouse() {
        System.out.println("Catch the mouse");
    }
}

public class CatDemo {
    public static void main(String[] args) {
        Cat cat = new Cat();
        System.out.println("ID: " + cat.catID);
        System.out.println("Source: " + cat.source);
        cat.makeSound();
        cat.catchMouse();
    }
}

