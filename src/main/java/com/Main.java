import java.sql.*;

public class Main {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jdbc_project",
                    "root",
                    "12345"
            );

            Statement st = con.createStatement();

            String sql = "SELECT * FROM student";
            ResultSet rs = st.executeQuery(sql);  // Correct

            rs.next();  // move to first row

            System.out.println(
                    rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("age") + " " +
                            rs.getString("course") + " " +
                            rs.getString("completed")
            );



//            int rowaffected=st.executeUpdate(sql);
//            System.out.println(rowaffected + "Table updated successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}