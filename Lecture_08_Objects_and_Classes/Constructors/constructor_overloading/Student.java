/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_08_Objects_and_Classes.Constructors.constructor_overloading;

/**
 *
 * @author Fishinyx
 */
public class Student {
    int id;
    String name;
    int age;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, int age) {
        this(id, name);
        this.age = age;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}

