import java.sql.*;
public class ManageTransactions {
    public static void main(String[] mst) {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mkdb3", "root", "kb1234"
            );
            con.setAutoCommit(false);
            Statement stmt = con.createStatement();
            stmt.executeUpdate("INSERT INTO students3 (id, name, age) VALUES (101, 'Manthan', 19)");
            stmt.executeUpdate("UPDATE students3 SET age = 20 WHERE id = 101");
            con.commit();
            System.out.println("Manthan Your Transaction committed successfully");
        } catch (Exception e) {
            System.out.println("Error occurred! Rolling back changes");
            System.out.println(e);
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
