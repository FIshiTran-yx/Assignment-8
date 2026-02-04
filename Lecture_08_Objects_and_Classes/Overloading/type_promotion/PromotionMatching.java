/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_08_Objects_and_Classes.Overloading.type_promotion;

/**
 *
 * @author Fishinyx
 */
public class PromotionMatching {
    public void display(int a) {
        System.out.println("Integer: " + a);
    }

    public void display(double a) {
        System.out.println("Double: " + a);
    }

    public static void main(String[] args) {
        PromotionMatching obj = new PromotionMatching();
        obj.display(5);
        obj.display(5.0);
        obj.display(5L);
    }
}