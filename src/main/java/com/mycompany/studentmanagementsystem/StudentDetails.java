
package com.mycompany.studentmanagementsystem;

public class StudentDetails {
     private String name;
     private int id;
     private int age;
     private double grade;
     
     public StudentDetails(String name,int id, int age, double grade){
         this.name = name;
         this.id = id;
         this.age = age;
         this.grade = grade;
     }
     
     public String getName(){
         return name;
     }
     public void setName(String name){
       this.name = name;
   }
     public int getID(){
         return id;
     }
     public void setId(int id){
       this.id = id;
   }
    public int getAge(){
         return age;
     }
     public void setAge(int age){
       this.age = age;
     }
     
      public double getGrade(){
         return grade;
     }
    public void setGrade(double grade){
       this.grade = grade;
    }
}
