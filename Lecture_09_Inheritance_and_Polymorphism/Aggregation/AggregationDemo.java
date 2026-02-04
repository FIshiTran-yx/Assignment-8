/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lecture_09_Inheritance_and_Polymorphism.Aggregation;

/**
 *
 * @author Fishinyx
 */
class Author {
    private String authorID;
    private String name;

    public Author(String authorID, String name) {
        this.authorID = authorID;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Author{ID='" + authorID + "', name='" + name + "'}";
    }
}

class Book {
    private String bookID;
    private String title;
    private Author author;

    public Book(String bookID, String title, Author author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{ID='" + bookID + "', title='" + title + "', author=" + author + "}";
    }
}

public class AggregationDemo {
    public static void main(String[] args) {
        Author author = new Author("101", "Napoleon Hill");
        Book book = new Book("1", "Think And Grow Rich", author);
        System.out.println("Book information: " + book);
    }
}

