/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import java.text.DecimalFormat;

/**
 *
 * @author Studio20-15
 */
public class Student {
    DecimalFormat df = new DecimalFormat("#.##");
    
    private String name;
    private String id;
    private int age;
    private double[] grades;

    public Student() {
    }

    public Student(String name,String id, int age, double[] grades) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double[] getGrades() {
        return grades;
    }

    public void setGrades(double[] grades) {
        this.grades = grades;
    }

    public String viewGrades(){
        String display = " ";
        for(int i = 0; i<  grades.length; i++){
            display += df.format(grades[i]) + " ";
        }
        return display;
                
    }
    
    @Override
    public String toString() {
        return name + ", id - " + id + ", age - " + age + ", grades - " +'{'+ viewGrades() + '}';
    }
    
}
