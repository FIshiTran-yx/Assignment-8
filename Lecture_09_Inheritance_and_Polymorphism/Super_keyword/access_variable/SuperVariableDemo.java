/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Super_keyword.access_variable;

/**
 *
 * @author Fishinyx
 */
class Dog {
    int price = 1000;
}

class Husky extends Dog {
    int price = 1500;

    void displayPrice() {
        System.out.println("Dog's price: " + super.price);
        System.out.println("Husky's price: " + price);
    }
}

public class SuperVariableDemo {
    public static void main(String[] args) {
        Husky husky = new Husky();
        husky.displayPrice();
    }
}
