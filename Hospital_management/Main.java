package Hospital_management;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. View Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. View Appointments");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter gender: ");
                    String gender = sc.nextLine();

                    Patients.addPatient(name, age, gender);
                    break;

                case 2:
                    Patients.viewPatients();
                    break;

                case 3:
                    DoctorDAO.viewDoctors();
                    break;

                case 4:
                    System.out.print("Enter patient ID: ");
                    int patientId = sc.nextInt();

                    System.out.print("Enter doctor ID: ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter appointment date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter the reason for the appointment : ");
                    String reason = sc.nextLine();

                    Patients.bookAppointment(patientId, doctorId, date , reason);
                    break;
                
                case 5:
                    Patients.printAppointments();
                    break;
                case 6:
                    System.out.println("Exiting system. Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}