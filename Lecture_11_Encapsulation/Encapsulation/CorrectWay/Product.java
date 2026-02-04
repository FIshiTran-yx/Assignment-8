/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.Encapsulation.CorrectWay;

/**
 *
 * @author Fishinyx
 */
public class Product {
    private double price;

    public void setPrice(double price) {
        if (price > 1000) {
            this.price = price;
        } else {
            System.out.println("Price must be greater than 1000");
        }
    }

    public double getPrice() {
        return price;
    }
}