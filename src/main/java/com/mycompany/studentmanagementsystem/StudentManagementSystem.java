

package com.mycompany.studentmanagementsystem;
//import java.util.NoSuchElementException;
import java.util.InputMismatchException;
import java.util.Scanner;
public class StudentManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Students students = new Students();
        int input =0;
      
        do{
              try{
             System.out.println("0. Exit");     
            System.out.println("1. Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.Edit Student Details");
             System.out.println("4.Remove Students");
              System.out.println("5.Display Average grade");
            System.out.println("Enter your Choice:");
            input = scanner.nextInt();
             
             switch(input){
                 case 0:
                     System.exit(0);
                case 1:
                   
                     System.out.println("Enter your name:");
                     String name = scanner.next();
                     System.out.println("Enter your ID:");
                     int id = scanner.nextInt();
                     System.out.println("Enter your age");
                     int age = scanner.nextInt();
                     System.out.println("Enter your grade");
                     double grade = scanner.nextDouble();
                     students.addStudents(name, id,age,grade);
                     break;
                   
                 case 2:
                    System.out.println("=====Students Stored====");
                    students.displayDetails();
                    break;
                 case 3:
                     System.out.println("Enter student ID to edit student details:");
                     int studentid = scanner.nextInt();
                     students.editStudent(studentid, scanner);
                     break;
                 case 4:
                     System.out.println("Enter student ID you wish to remove");
                     int studentId = scanner.nextInt();
                     students.removeStudents(studentId);
                     break;
                 case 5:
                     System.out.println("=====Average grade====");
                     students.displayAverage();
                     break;
                 default:
                     System.out.println("Ivalid Choice");
                     break;
             }
        }catch(InputMismatchException e){
                  System.out.println("Invalid input, please enter valid input ");
        }catch(Exception e){
                  System.out.println("Invalid input " + e.getMessage());
        }
        } while(input > 0);
                  
              }
        
    
        }

        
        
         
        


