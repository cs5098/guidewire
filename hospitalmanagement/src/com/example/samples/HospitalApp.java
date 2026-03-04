package com.example.samples;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class HospitalApp {
    static class Patient {
        final int id;
        String name;
        int age;
        String phone;

        Patient(int id, String name, int age, String phone) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.phone = phone;
        }

        @Override
        public String toString() {
            return "Patient{id=" + id + ", name='" + name + "', age=" + age + ", phone='" + phone + "'}";
        }
    }

    static class Appointment {
        final int apptId;
        final int patientId;
        String doctor;
        LocalDate date;
        LocalTime time;

        Appointment(int apptId, int patientId, String doctor, LocalDate date, LocalTime time) {
            this.apptId = apptId;
            this.patientId = patientId;
            this.doctor = doctor;
            this.date = date;
            this.time = time;
        }

        @Override
        public String toString() {
            return "Appt{id=" + apptId + ", patientId=" + patientId + ", doctor='" + doctor + "', " + date + " " + time + "}";
        }
    }

    static final Scanner sc = new Scanner(System.in);
    static int patientSeq = 100;
    static int apptSeq = 500;
    static final Map<Integer, Patient> patients = new HashMap<>();
    static final List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== HOSPITAL SYSTEM ===");
            System.out.println("1. Register Patient");
            System.out.println("2. List Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. List Appointments (All)");
            System.out.println("5. List Appointments by Date");
            System.out.println("6. List Appointments by Patient");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int ch = safeInt();
            switch (ch) {
                case 1 -> registerPatient();
                case 2 -> listPatients();
                case 3 -> bookAppointment();
                case 4 -> listAppointments();
                case 5 -> listAppointmentsByDate();
                case 6 -> listAppointmentsByPatient();
                case 7 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void registerPatient() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Age: ");
        int age = safeInt();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        int id = ++patientSeq;
        patients.put(id, new Patient(id, name, age, phone));
        System.out.println("Patient registered with ID: " + id);
    }

    static void listPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients.");
            return;
        }
        patients.values().forEach(System.out::println);
    }

    static void bookAppointment() {
        System.out.print("Patient ID: ");
        int pid = safeInt();
        if (!patients.containsKey(pid)) {
            System.out.println("No such patient.");
            return;
        }
        System.out.print("Doctor: ");
        String doctor = sc.nextLine().trim();
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Time (HH:MM): ");
        LocalTime time = LocalTime.parse(sc.nextLine().trim());

        int aid = ++apptSeq;
        appointments.add(new Appointment(aid, pid, doctor, date, time));
        System.out.println("Appointment booked with ID: " + aid);
    }

    static void listAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments.");
            return;
        }
        appointments.forEach(System.out::println);
    }

    static void listAppointmentsByDate() {
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim());
        appointments.stream().filter(a -> a.date.equals(date)).forEach(System.out::println);
    }

    static void listAppointmentsByPatient() {
        System.out.print("Patient ID: ");
        int pid = safeInt();
        appointments.stream().filter(a -> a.patientId == pid).forEach(System.out::println);
    }

    static int safeInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}