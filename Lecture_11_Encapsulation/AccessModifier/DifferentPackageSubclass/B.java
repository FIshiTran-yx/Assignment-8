/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.AccessModifier.DifferentPackageSubclass;

/**
 *
 * @author Fishinyx
 */
import Lecture_11_Encapsulation.AccessModifier.DifferentPackageSubclass.A;

public class B extends A {
    public static void main(String[] args) {
        B b = new B();
        System.out.println(b.pro);
        System.out.println(b.pbl);
    }
}

