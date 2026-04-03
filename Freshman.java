package com.mycompany.csc325_oop_designreview_lab;

// make class a child of Student
public class Freshman extends Student {

    private int credits;

    // call student to initialize default values
    public Freshman(String name, short age, int credits) {
        super(name, age);
        this.credits = credits;
    } // ends stud con

    // return string for freshman
    @Override
    public String toString() {
        return "Freshman: " + getName() + ", Age: " + getAge() + ", Credits: " + credits + ", GPA: " + getGpa();
    } // ends toString

} // ends freshman
