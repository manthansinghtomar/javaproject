import java.sql.*;

public class basic_JDBC {
    public static void main(String[] mst) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "kb1234";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");

            try (
                Connection con = DriverManager.getConnection(url, user, pass);
                Statement st = con.createStatement()
            ) {
                System.out.println("Connected to Database!");

                String create = "CREATE TABLE IF NOT EXISTS student (id INT PRIMARY KEY, name VARCHAR(30), age INT)";
                st.executeUpdate(create);
                System.out.println("Table Created or Already Exists");

                String insert = "INSERT INTO student (id, name, age) VALUES (?, ?, ?) "
                              + "ON DUPLICATE KEY UPDATE name = VALUES(name), age = VALUES(age)";
                
                try (PreparedStatement ps = con.prepareStatement(insert)) {
                    ps.setInt(1, 1);
                    ps.setString(2, "Manthan");
                    ps.setInt(3, 19);
                    ps.executeUpdate();

                    ps.setInt(1, 2);
                    ps.setString(2, "Kanika");
                    ps.setInt(3, 19);
                    ps.executeUpdate();
                }
                System.out.println("Data Inserted or Updated Successfully");

                try (ResultSet rs = st.executeQuery("SELECT * FROM student")) {
                    System.out.println("\nID\tName\tAge");
                    System.out.println("------------------------");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getInt("age"));
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
