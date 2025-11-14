import java.sql.*;
import java.util.Scanner;

public class CURD {
    public static void main(String[] mst) {
        String url = "jdbc:mysql://localhost:3306/mkdb2";
        String user = "root"; 
        String pass = "kb1234"; 

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println(" Connected to Database mkdb2!");

            while (true) {
                System.out.println("\n===== STUDENT CRUD MENU =====");
                System.out.println("1. Insert Record");
                System.out.println("2. Display Records");
                System.out.println("3. Update Record");
                System.out.println("4. Delete Record");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int ch = sc.nextInt();

                if (ch == 1) {
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("INSERT INTO students2(name, age) VALUES(?, ?)");
                    ps.setString(1, name);
                    ps.setInt(2, age);
                    ps.executeUpdate();
                    System.out.println(" Record inserted successfully!");

                } else if (ch == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM students2");
                    System.out.println("\nID\tName\tAge");
                    System.out.println("----------------------");
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3));
                    }

                } else if (ch == 3) {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new Name: ");
                    String name = sc.next();
                    System.out.print("Enter new Age: ");
                    int age = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("UPDATE students2 SET name=?, age=? WHERE id=?");
                    ps.setString(1, name);
                    ps.setInt(2, age);
                    ps.setInt(3, id);

                    int rows = ps.executeUpdate();
                    if (rows > 0)
                        System.out.println("Record updated successfully!");
                    else
                        System.out.println("Record not found!");

                } else if (ch == 4) {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("DELETE FROM students2 WHERE id=?");
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    if (rows > 0)
                        System.out.println("Record deleted successfully!");
                    else
                        System.out.println("Record not found!");

                } else if (ch == 5) {
                    System.out.println("Exiting Program... Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid choice, please try again!");
                }
            }

            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
