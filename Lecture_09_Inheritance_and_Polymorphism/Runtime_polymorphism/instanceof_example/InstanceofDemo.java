/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Runtime_polymorphism.instanceof_example;

/**
 *
 * @author Fishinyx
 */
import java.util.ArrayList;

class Animal {}
class Dog extends Animal {}
class Cat extends Animal {}

public class InstanceofDemo {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Cat());
        animals.add(new Dog());
        animals.add(new Cat());

        int dogCount = 0, catCount = 0;

        for (Animal a : animals) {
            if (a instanceof Dog) dogCount++;
            else if (a instanceof Cat) catCount++;
        }

        System.out.println("cat: " + catCount);
        System.out.println("dog: " + dogCount);
    }
}
