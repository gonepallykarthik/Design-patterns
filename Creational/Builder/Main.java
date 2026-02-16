package Creational.Builder;

import Creational.Builder.Student.StudentBuilder;

public class Main {
    public static void main(String[] args) {
        System.out.println("Builder Design Pattern");
        
        StudentBuilder studentBuilder = new Student.StudentBuilder(); 
        Student st1 = studentBuilder
                        .setName("Sravan")
                        .setRollNo(13)
                        .setSchoolName("asd ")
                        .setStudentId(10001)
                        .build();

        System.out.println(st1.getName());
        System.out.println(st1.getSchoolName());
    }   
}
