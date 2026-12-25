
import java.sql.*;
import java.util.Scanner;

class CRUD {

    public static void main(String args[]) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hotel",
            "root",
            "root"
        );

        Scanner sc = new Scanner(System.in);

        Statement st = con.createStatement();

        // Insert
        st.executeUpdate(
            "INSERT INTO guest VALUES(1,'Rahul','1')"
        );
        System.out.println("Record Inserted");

        st.executeUpdate(
            "INSERT INTO guest VALUES(2,'Ram','2')"
        );
        System.out.println("Record Inserted");

        // Display
        ResultSet rs = st.executeQuery("SELECT * FROM guest");

        while(rs.next()) {
            System.out.println(
                rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3)
            );
        }

        // Update
        st.executeUpdate(
            "UPDATE guest SET room='101' WHERE id=1"
        );
        System.out.println("Record Updated");

        // Delete
        st.executeUpdate(
            "DELETE FROM guest WHERE id=1"
        );
        System.out.println("Record Deleted");

        con.close();
    }
}
