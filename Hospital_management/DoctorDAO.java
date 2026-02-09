package Hospital_management;
import java.sql.*;

public class DoctorDAO {

    public static void viewDoctors() {
        String sql = "SELECT * FROM doctors";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\nID | Name | Department");
            System.out.println("----------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("dept")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
