/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.StaticKeyword.StaticMethod;

/**
 *
 * @author Fishinyx
 */
public class Student {
    int id;
    String name;
    static String school = "DTU";

    static void changeSchool() {
        school = "FPT";
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name + " " + school);
    }

    public static void main(String[] args) {
        Student.changeSchool();
        Student s1 = new Student(111, "Trang");
        Student s2 = new Student(222, "Duong");
        s1.display();
        s2.display();
    }
}
