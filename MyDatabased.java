import java.sql.*;

class MyDatabased {

    public static void main(String[] args){

        String url = "jdbc:mysql://localhost:3306/cse16";
        String user = "root";
        String password = "password";

        //Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con=null;

        Statement stmt=null;

        ResultSet rs=null;
        // Example using try-with-resources (closes resources automatically)
        try {
            con = DriverManager.getConnection(url, user, password);
            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM users");

            while (rs.next()) {
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString(2));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}