import java.sql.*;

public class JDBCPreaparedCallable {

  public static void main(String[] mst) {
    String url = "jdbc:mysql://localhost:3306/mkdb";
    String user = "root";
    String password = "kb1234";

    Connection con = null;
    PreparedStatement ps = null;
    CallableStatement cs = null;

    try {
      Class.forName("com.mysql.cj.jdbc.Driver");

      con = DriverManager.getConnection(url, user, password);
      System.out.println("Connected to mkdb database ");

      String query = "INSERT INTO students (name, age) VALUES (?, ?)";
      ps = con.prepareStatement(query);
      ps.setString(2, "kanika");
      ps.setInt(3, 19);

      int rows = ps.executeUpdate();
      System.out.println(rows + " row inserted using PreparedStatement ");

      cs = con.prepareCall("{call getStudentName(?, ?)}");
      cs.setInt(1, 2);
      cs.registerOutParameter(2, Types.VARCHAR);

      cs.execute();
      String studentName = cs.getString(2);
      System.out.println("Student name from CallableStatement: " + studentName);
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        if (ps != null) ps.close();
        if (cs != null) cs.close();
        if (con != null) con.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }
}
