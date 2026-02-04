/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.StaticKeyword.WithStaticVariable;

/**
 *
 * @author Fishinyx
 */
public class Counter {
    static int count = 0;

    Counter() {
        count++;
        System.out.println(count);
    }

    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();
    }
}

