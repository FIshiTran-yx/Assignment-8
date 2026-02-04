/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.FinalKeyword.FinalMethod;

/**
 *
 * @author Fishinyx
 */
class A {
    final void display() {
        System.out.println("Hello");
    }
}

class B extends A {
    // void display() X override không được
}

public class Processor {
    public static void main(String[] args) {
        new A().display();
    }
}
