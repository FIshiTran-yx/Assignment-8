/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.Encapsulation.CorrectWay;

/**
 *
 * @author Fishinyx
 */
public class Processor {
    public static void main(String[] args) {
        Product p = new Product();
        p.setPrice(500);
        p.setPrice(1500);
        System.out.println(p.getPrice());
    }
}
