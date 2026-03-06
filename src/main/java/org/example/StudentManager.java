package org.example;

import java.util.*;

public class StudentManager {

    public static void removeLowPerformers(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3.0);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3.0) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        boolean hasStudents = false;

        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println("- " + student.getName());
                hasStudents = true;
            }
        }

        if (!hasStudents) {
            System.out.println("На данном курсе нет студентов.");
        }
        System.out.println(); // Пустая строка для разделения вывода
    }
}

