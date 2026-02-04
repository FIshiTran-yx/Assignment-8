/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_08_Objects_and_Classes.ThisKeyword.method_invocation;

/**
 *
 * @author Fishinyx
 */
public class Demo {
    void show() {
        System.out.println("method is invoked");
    }

    void call() {
        this.show();
    }
}

