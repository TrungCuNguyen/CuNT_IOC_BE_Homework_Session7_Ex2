package org.example;

public class Student {
    String studentId;
    String studentName;
    int age;
    public static void main(String[] args) {
    }

    public void displayData() {
        System.out.println("Mã sinh viên: " + this.studentId);
        System.out.println("Tên sinh viên: " + this.studentName);
        System.out.println("Tuổi: " + this.age);
    }
}