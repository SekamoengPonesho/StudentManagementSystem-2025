
package com.mycompany.studentmanagementsystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Students {
ArrayList<StudentDetails> students = new ArrayList<>();

    public void addStudents(String name, int id, int age, double grade){
        students.add(new StudentDetails(name,id,age, grade));
        System.out.println("Student has been added");
        
    }
    public void displayDetails(){
        if(students.isEmpty()){
            System.out.println("No details to display!");
        }
        else{
            
            for(StudentDetails names : students){
            System.out.println("-"+ names.getName() + " " + names.getID() + " " + names.getAge() + " " +names.getGrade());   
        }
        }  
    }
    
    //adding the editing method..
    public void editStudent(int studentID, Scanner scanner) {
    for (StudentDetails student : students) {
        if (student.getID() == studentID) {
            System.out.print("Enter new name (leave blank to keep current): ");
            String newName = scanner.nextLine();
            if (!newName.trim().isEmpty()) {
                student.setName(newName);
            }

            System.out.print("Enter new age (leave blank to keep current): ");
            String ageInput = scanner.nextLine();
            if (!ageInput.trim().isEmpty()) {
                try {
                    int newAge = Integer.parseInt(ageInput);
                    student.setAge(newAge);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age. Keeping the old value.");
                }
            }

            System.out.print("Enter new grade (leave blank to keep current): ");
            String gradeInput = scanner.nextLine();
            if (!gradeInput.trim().isEmpty()) {
                try {
                    double newGrade = Double.parseDouble(gradeInput);
                    student.setGrade(newGrade);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid grade. Keeping the old value.");
                }
            }

            System.out.println("Student information updated successfully.");
            return;
        }
    }
    System.out.println("Student with ID " + studentID + " not found.");
}
    
    public void removeStudents(int studentId){
      boolean removed = false;
       Iterator<StudentDetails>iterator = students.iterator();
       while(iterator.hasNext()){
           StudentDetails student = iterator.next();
           if(student.getID() == studentId){
               iterator.remove();
               removed = true;
               System.out.println("Student Removed!");
               break;
           }
       }
    }
    
    public void displayAverage(){
        double total = 0;
         if(students.isEmpty()){
            System.out.println("No details to display!");
        }
         else{
             
             for(StudentDetails names : students){
                 total=+ names.getGrade();
             }
          
           double average = total/students.size();
           System.out.println("Average is:" + average);
         }
    }
    
}
