/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_11_Encapsulation.AccessModifier.SamePackageSubclass;

/**
 *
 * @author Fishinyx
 */
public class AccessModifier2 extends AccessModifier1 {

    public void display() {
        // System.out.println(pvt); ❌ private
        System.out.println(df);
        System.out.println(pro);
        System.out.println(pbl);
    }

    public static void main(String[] args) {
        new AccessModifier2().display();
    }
}
