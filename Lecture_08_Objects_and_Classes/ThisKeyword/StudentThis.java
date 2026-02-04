/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_08_Objects_and_Classes.ThisKeyword;

/**
 *
 * @author Fishinyx
 */
public class StudentThis {
    int rollno;
    String name;
    float fee;

    // Constructor: dùng 'this' để trỏ đến biến của class
    public StudentThis(int rollno, String name, float fee) {
        this.rollno = rollno;
        this.name = name;
        this.fee = fee;
    }

    void display() {
        System.out.println(rollno + " " + name + " " + fee);
    }

    public static void main(String[] args) {
        // Khởi tạo đối tượng cụ thể
        StudentThis s1 = new StudentThis(101, "An", 5000f);
        StudentThis s2 = new StudentThis(102, "Binh", 6000f);

        s1.display();
        s2.display();
    }
}
