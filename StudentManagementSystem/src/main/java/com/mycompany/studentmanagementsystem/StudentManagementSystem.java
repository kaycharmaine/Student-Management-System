/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.studentmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Studio20-15
 */
public class StudentManagementSystem {

    public static void main(String[] args) {
        manageStudent();
    }

    public static void manageStudent() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        StudentManager sm = new StudentManager(students);

        while (true) {
            System.out.print("""
                               Action:
                               1 - Add student
                               2 - Edit student details
                               3 - Remove student
                               4 - Get student average
                               5 - Exit
                               Response: """);
            int option = sc.nextInt();
            sc.nextLine();
            System.out.println("");

            switch (option) {
                case 1:
                    System.out.print("Enter student details: \nName: ");
                    String name = sc.nextLine();
                    System.out.print("");
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    if(!validateID(id)){
                        System.out.println("Invalid ID!\n");
                        break;
                    }
                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.println("Enter student grades: ");
                    double[] grades = new double[3];
                    for (int i = 0; i < grades.length; i++) {
                        double grade = sc.nextDouble();
                        grades[i] = grade;
                    }
                    sm.addStudent(new Student(name, id, age, grades));
                    System.out.println("");
                    break;
                case 2:

                    try {
                        System.out.print("Enter student ID: ");
                        String id2 = sc.nextLine();
                        sm.editGrades(id2);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }

                    System.out.println("");
                    break;
                case 3:
                    System.out.print("Enter student ID: ");
                    String searchId = sc.nextLine();
                    try {
                        sm.removeStudent(searchId);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    System.out.println("");
                    break;
                case 4:
                    System.out.println("Enter student ID to claculate their average mark");
                    String idSearch = sc.nextLine();
                    try {
                        sm.getAverage(idSearch);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    System.out.println("");
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invaid Option!");
                    break;
            }
        }
    }

    public static boolean validateID(String id) {
        boolean isValid = false;
        
        if (id.length() < 13 || id.length() > 13) {
            isValid = false;
            for (int i = 0; i < id.length(); i++) {
                if (!Character.isDigit(id.charAt(i))) {
                    isValid = false;
                    break;
                }
            }
        } else{
            isValid = true;
        }
        return isValid;
    }
}
