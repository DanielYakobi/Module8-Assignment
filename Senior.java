package com.mycompany.csc325_oop_designreview_lab;

// make class a child of Student
public class Senior extends Student{

    private int credits;

    // call student to initialize default values
    public Senior(String name, short age, int credits) {
        super(name, age);

        // check credit count at least 85
        if (credits >= 85) {
            this.credits = credits;
        }
        else {
            this.credits = 85;
            System.out.println("Senior credits can't be lower than 85");
        }    // ends else
    }
    // return string for senior
    @Override
    public String toString() {
        return "Senior: " + getName() + ", Age: " + getAge() + ", Credits: " + credits + ", GPA: " + getGpa();
    }

} // ends senior
