import java.sql.*;
import java.util.*;

void main() throws Exception {
        /*
        import the package
        load and register
        create connection
        create statement
        execute statement
        proces the results
        close
         */

    String url = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/postgres");
    String uname = System.getenv().getOrDefault("DB_USER", "postgres");
    String pass = System.getenv("DB_PASSWORD");
    if (pass == null || pass.isBlank()) {
        throw new IllegalStateException("Set the DB_PASSWORD environment variable before running.");
    }

//    int sid = 101;
//    String snam = "Max";
//    int marks = 48;
//
//
//    String sql = "insert into student values (" + sid +", '"+ snam +"', "+ marks +")";
////        Class.forName("org.postgresql.Driver");
//    Connection con = DriverManager.getConnection(url, uname, pass);
//    IO.println("Connection Established");
//    Statement st = con.createStatement();
////    ResultSet rs =  st.executeQuery(sql);
////    rs.next();
////    String name = rs.getString("sname");
////    IO.println("Name of the student is " + name);
//
////    while (rs.next()) {
////        IO.print(rs.getInt(1) + " - ");
////        IO.print(rs.getString(2) + " - ");
////        IO.println(rs.getInt(3));
////
////    }
//    st.execute(sql);

    int sid = 103;
    String snam = "Rahul";
    int marks = 75;


    String sql = "insert into student values (?,?,?)";
//        Class.forName("org.postgresql.Driver");
    Connection con = DriverManager.getConnection(url, uname, pass);
    IO.println("Connection Established");
    PreparedStatement st = con.prepareStatement(sql);
    st.setInt(1, sid);
    st.setString(2, snam);
    st.setInt(3, marks);

    st.execute();

    con.close();
    IO.println("Connection Closed");
}
