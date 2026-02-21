/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jrvariables2;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class JrVariables2 {

    public static void main(String[] args) {
        //scanneris used in console(terminal) to ask for user inputs
        
        Scanner scan = new Scanner(System.in);
        
        String strStudent ;
        String strName ;
        
        
        System.out.print("Enter your student ID: ");
        strStudent = scan.nextLine();
        
        System.out.print("Enter your name: ");
        strName = scan.nextLine();
        
       System.out.println("STUDENT REPORT");
       System.out.println("---------------------------");
       System.out.println("STUDENT NUMBER: " + strStudent);
       System.out.println("STUDENT NAME: " + strName);
       
        
        
    }
}
