package Hospital_management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Patients {
    public static void addPatient(String name, int age, String gender) {
    String sql = "INSERT INTO patients(name, age, gender) VALUES (?, ?, ?)";

    try (Connection conn = DbConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, name);
        stmt.setInt(2, age);
        stmt.setString(3, gender);
        stmt.executeUpdate();

        System.out.println("Patient added successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public static void viewPatients() {
    String sql = "SELECT * FROM patients";

    try (Connection conn = DbConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        System.out.println("ID | Name | Age | Gender");
        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getInt("age") + " | " +
                rs.getString("gender")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void bookAppointment(int patientId, int doctorId, String date , String reason) {
    String sql = """
        INSERT INTO appointments(patient_id, doctor_id, appointment_date,reason)
        VALUES (?, ?, ? ,?)
    """;

    try (Connection conn = DbConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, patientId);
        stmt.setInt(2, doctorId);
        stmt.setDate(3, java.sql.Date.valueOf(date));
        stmt.setString(4,reason);

        stmt.executeUpdate();
        System.out.println("Appointment booked!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public static void printAppointments()
    {
        String query = "select * from appointments";

        try(Connection conn = DbConnection.getConnection())
        {
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            System.out.println("ID | PATIENT_ID | DOCTOR_ID | DATE | REASON");
        System.out.println("-------------------------------------------");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + "  | " +
                rs.getInt("patient_id") + "        | " +
                rs.getInt("doctor_id") + "      | " +
                rs.getDate("appointment_date") + "   | " +
                rs.getString("reason")
            );
        }
        }
        
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }


}
