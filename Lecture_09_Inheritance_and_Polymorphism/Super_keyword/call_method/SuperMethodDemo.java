/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Super_keyword.call_method;

/**
 *
 * @author Fishinyx
 */
class Dog {
    void displayPrice() {
        System.out.println("Dog's price is 1000 USD");
    }
}

class Husky extends Dog {
    void displayInformation() {
        super.displayPrice();
        System.out.println("Husky's price is 1500 USD");
    }
}

public class SuperMethodDemo {
    public static void main(String[] args) {
        Husky husky = new Husky();
        husky.displayInformation();
    }
}
