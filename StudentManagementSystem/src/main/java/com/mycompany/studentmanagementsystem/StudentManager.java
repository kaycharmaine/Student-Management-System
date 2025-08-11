/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Studio20-15
 */
public class StudentManager {

    private Student student;
    private ArrayList<Student> students;

    public StudentManager(ArrayList<Student> students) {
        this.student = student;
        this.students = students;
    }

    public void addStudent(Student st) {
        students.add(st);
        System.out.println(st.getName() + " has been added successfully.\n");
        System.out.println("STUDENT LIST:");
        for (Student stu : students) {
            System.out.println(stu);
        }
    }

    public void editGrades(String id) throws Exception{
        double[] newMarks = new double[3];
        boolean isFound = false;
        for (Student st : students) {
            if (id.equals(st.getId())) {
                isFound = true;
                for(int i = 0; i < st.getGrades().length; i++){
                    System.out.print("New grade " + (i+1) + ": ");
                    Scanner sc = new Scanner(System.in);
                    double newGrade = sc.nextInt();
                    newMarks[i] = newGrade;
                }
                st.setGrades(newMarks);
                break;
            }
        }
        if(isFound){
            System.out.println("\nSTUDENT LIST:");
            for (Student stu : students) {
                System.out.println(stu);
            }
        }else{
            
            throw new Exception("Student not found!");
        }
    }

    public void removeStudent(String id) throws Exception {
        boolean isStudentFound = false;
        for (Student s : students) {
            if (id.equals(s.getId())) {
                isStudentFound = true;
                students.remove(s);
                break;
            }
        }
        if(isStudentFound){
            System.out.println("Student of ID " + id + " has been removed successfully.\n");
            System.out.println("STUDENT LIST:");
            for (Student stu : students) {
                System.out.println(stu);
            }
        }else{
            throw new Exception("Student not found!");
        }
    }

    public double getAverage(String id) throws Exception{
        DecimalFormat df = new DecimalFormat("#.##");
        double average = 0.00;
        double totalGrades = 0.00;
        boolean found = false;

        for (Student st : students) {
            if (id.equals(st.getId())) {
                found = true;
                for (int i = 0; i < st.getGrades().length; i++) {
                    totalGrades += st.getGrades()[i];
                }
                average = totalGrades / st.getGrades().length;
            }
        }
        if(found){
            System.out.println("Grade Average: " + average + "%");
            return average;
        }else{
            throw new Exception("Student not found!");
        }
        
    }
    
   
    
}
