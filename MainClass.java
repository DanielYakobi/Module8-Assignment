/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */

public class MainClass {

 public static void main(String[] args) {
     // create instances of freshman and senior
     Freshman std1= new Freshman("James", (short) 20, 12); // name, age, credits
     Senior std2 = new Senior("John", (short) 30, 90);

     // set  gpa of student using the scanner + user input
     Scanner scanner = new Scanner(System.in);

     System.out.println("Enter GPA for " + std1.getName() + ": ");
     std1.setGpa(scanner.nextDouble());

     System.out.println("Enter GPA for " + std2.getName() + ": ");
     std2.setGpa(scanner.nextDouble());

    // print output w/ toString
     System.out.println(std1);
     System.out.println(std2);

	}
} // ends main

