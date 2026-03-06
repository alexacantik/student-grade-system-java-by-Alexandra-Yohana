/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Student {
        private String studentId;
    private String name;
    private int age;

    public Student() {
    }

    public Student(String studentId, String name, int age) {
        this.studentId = studentId;
        this.name = name;
        setAge(age);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if(studentId != null && !studentId.isEmpty()){
            this.studentId = studentId;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name != null && !name.isEmpty()){
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0 && age <= 100){
            this.age = age;
        } else {
            System.out.println("Age must be between 1 - 100");
        }
    }

    public void displayStudent(){
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
    }
}
