package com.prajwal;

public class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    String course;

    Student(String name, String course) {
        super(name);
        this.course = course;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Prajwal", "Computer Science");
        s1.display();
    }
}