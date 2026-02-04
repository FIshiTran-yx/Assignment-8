/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_08_Objects_and_Classes.ThisKeyword.without_this;

/**
 *
 * @author Fishinyx
 */
public class Student {
    int id;
    String name;

    Student(int id, String name) {
        id = id;
        name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

