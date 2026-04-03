/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
// make class a child of Human
public class Student extends Human{

	// create GPA + address  field
	private double gpa;
    private String address;

    // call human to initialize default values
    public Student(String name, short age)  {
        super(name, age);
        this.gpa = 0.0;
        this.address = "2350 Broadhollow Rd";
    }

    // getter for gpa
    public double getGpa() {
        return gpa;
    }

    // setter for gpa
    public void setGpa (double gpa) {
        this.gpa = gpa;
    }

    // implment methods from parent
    @Override
    public String getAddress() {
        return address;
    }
    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student: " + getName() + ", Age: " + getAge() + ", GPA: " + gpa;
    }

} // ends student
