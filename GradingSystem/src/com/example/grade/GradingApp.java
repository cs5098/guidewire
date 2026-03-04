package com.example.grade;

import java.util.*;

public class GradingApp {
    static class Student {
        final int roll;
        String name;
        Map<String, Integer> marks = new LinkedHashMap<>(); // subject -> marks

        Student(int roll, String name) {
            this.roll = roll;
            this.name = name;
        }

        int total() {
            return marks.values().stream().mapToInt(Integer::intValue).sum();
        }

        double average() {
            return marks.isEmpty() ? 0.0 : total() * 1.0 / marks.size();
        }

        char grade() {
            double avg = average();
            if (avg >= 90) return 'A';
            if (avg >= 75) return 'B';
            if (avg >= 60) return 'C';
            if (avg >= 40) return 'D';
            return 'F';
        }

        @Override
        public String toString() {
            return "Student{roll=" + roll + ", name='" + name + "', total=" + total() +
                   ", avg=" + String.format("%.2f", average()) + ", grade=" + grade() + "}";
        }
    }

    static final Scanner sc = new Scanner(System.in);
    static final Map<Integer, Student> students = new LinkedHashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== GRADING SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add/Update Marks");
            System.out.println("3. View Report (one student)");
            System.out.println("4. View All Reports");
            System.out.println("5. Topper(s)");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int ch = safeInt();
            switch (ch) {
                case 1 -> addStudent();
                case 2 -> addMarks();
                case 3 -> viewOne();
                case 4 -> viewAll();
                case 5 -> toppers();
                case 6 -> { System.out.println("Bye!"); return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Roll No: ");
        int roll = safeInt();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        if (students.containsKey(roll)) {
            System.out.println("Roll already exists.");
            return;
        }
        students.put(roll, new Student(roll, name));
        System.out.println("Student added.");
    }

    static void addMarks() {
        System.out.print("Roll No: ");
        int roll = safeInt();
        Student s = students.get(roll);
        if (s == null) { System.out.println("No such student."); return; }
        while (true) {
            System.out.print("Subject (or 'done'): ");
            String sub = sc.nextLine().trim();
            if (sub.equalsIgnoreCase("done")) break;
            System.out.print("Marks (0-100): ");
            int m = safeInt();
            if (m < 0 || m > 100) { System.out.println("Invalid marks."); continue; }
            s.marks.put(sub, m);
            System.out.println("Saved.");
        }
    }

    static void viewOne() {
        System.out.print("Roll No: ");
        int roll = safeInt();
        Student s = students.get(roll);
        if (s == null) { System.out.println("Not found."); return; }
        System.out.println(s);
        s.marks.forEach((k, v) -> System.out.println("  " + k + ": " + v));
    }

    static void viewAll() {
        if (students.isEmpty()) { System.out.println("No records."); return; }
        students.values().forEach(System.out::println);
    }

    static void toppers() {
        OptionalInt max = students.values().stream().mapToInt(Student::total).max();
        if (max.isEmpty()) { System.out.println("No marks entered."); return; }
        int best = max.getAsInt();
        students.values().stream().filter(s -> s.total() == best).forEach(s -> {
            System.out.println("Topper: " + s.name + " (Roll " + s.roll + "), Total " + s.total());
        });
    }

    static int safeInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Enter a number: "); }
        }
    }
}