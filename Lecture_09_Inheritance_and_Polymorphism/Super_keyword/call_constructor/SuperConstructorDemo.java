/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Super_keyword.call_constructor;

/**
 *
 * @author Fishinyx
 */
class Dog {
    Dog() {
        System.out.println("Dog's constructor is invoked");
    }
}

class Husky extends Dog {
    Husky() {
        super();
        System.out.println("Husky's constructor is invoked");
    }
}

public class SuperConstructorDemo {
    public static void main(String[] args) {
        new Husky();
    }
}
