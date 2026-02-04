/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.StaticKeyword.StaticRestriction;

/**
 *
 * @author Fishinyx
 */
public class Processor {
    int number = 40;

    public static void main(String[] args) {
        // System.out.println(number); compile error
        System.out.println("Static method cannot access non-static variable");
    }
}

