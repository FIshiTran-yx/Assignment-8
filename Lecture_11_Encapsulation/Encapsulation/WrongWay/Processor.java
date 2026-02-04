/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.Encapsulation.WrongWay;

/**
 *
 * @author Fishinyx
 */
public class Processor {
    public static void main(String[] args) {
        Product p = new Product();
        p.price = -1000; // không hợp lý
        System.out.println(p.price);
    }
}
