import java.sql.*;

public class DB_handler_0216193 {
    String dbUrl= "jdbc:mysql://localhost:3306/assignment";
    String dbClass = "com.mysql.cj.jdbc.Driver";
    Connection conn ;
    Statement stat;
    PreparedStatement ps;
    ResultSet rs;



    public void checkDriver(){ //check if driver exists
        try {
            Class.forName(dbClass);
            System.out.println("MySQL Driver found!");
        }
        catch(ClassNotFoundException e){
            System.out.println("MySQL Driver not found!");
        }
    }

    public void connect() { //establish connection

        System.out.println("Connecting to database...");
        try {
            checkDriver(); //check if driver exists
            Class.forName(dbClass).newInstance();
            conn = DriverManager.getConnection(dbUrl, "root", "2592003123"); //MySQL path, username, password
            stat = conn.createStatement();

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void insert(){
        try {
            connect(); // connect to database

            //insert  records into Student Table

            ps = conn.prepareStatement("INSERT INTO STUDENT_0216193(SID, FNAME,LNAME) values (?,?,?)");
            ps.setInt(1, 216193);
            ps.setString(2, "Roaa");
            ps.setString(3, "AbdAlqader");
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO STUDENT_0216193(SID, FNAME,LNAME) values (?,?,?)");
            ps.setInt(1, 219621);
            ps.setString(2, "Ahmad");
            ps.setString(3, "Mousa");
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO STUDENT_0216193(SID, FNAME,LNAME) values (?,?,?)");
            ps.setInt(1, 218525);
            ps.setString(2, "Salma");
            ps.setString(3, "Kareem");
            ps.executeUpdate();

            //insert  records into courses Table

            ps = conn.prepareStatement("INSERT INTO COURSE_0216193(CID, COURSE_NAME,CREDIT) values (?,?,?)");
            ps.setInt(1, 1902224	);
            ps.setString(2, "Database Management Systems");
            ps.setInt(3, 3);
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO COURSE_0216193(CID, COURSE_NAME,CREDIT) values (?,?,?)");
            ps.setInt(1, 901420	);
            ps.setString(2, "Engineering Economy");
            ps.setInt(3, 3);
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO COURSE_0216193(CID, COURSE_NAME,CREDIT) values (?,?,?)");
            ps.setInt(1, 0302112);
            ps.setString(2, "Physics 102 Lab");
            ps.setInt(3, 1);
            ps.executeUpdate();


            //insert records into Register Table

            ps = conn.prepareStatement("INSERT INTO REGIST_0216193(CID, SID) values (?,?)");
            ps.setInt(1, 1902224);
            ps.setInt(2, 216193);
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO REGIST_0216193(CID, SID) values (?,?)");
            ps.setInt(1, 901420);
            ps.setInt(2, 216193);
            ps.executeUpdate();
            ps = conn.prepareStatement("INSERT INTO REGIST_0216193(CID, SID) values (?,?)");
            ps.setInt(1, 1902224);
            ps.setInt(2,218525 );
            ps.executeUpdate();


        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }

    public void select_Student(){ // view all rows from Student Table
        try {
            connect();
            ps = conn.prepareStatement("Select *  from STUDENT_0216193");
            rs = ps.executeQuery();
            System.out.println("ID            First Name          Last Name");
            while (rs.next()) {
                System.out.println("______________________________________________");
                System.out.println(rs.getInt("SID") + "           " + rs.getString("FNAME")+"             " + rs.getString("Lname"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        disconnect();}


    public void disconnect() // diconnect from database
    {
        System.out.println("Disconnecting from database...");
        try {
            if (!(conn.isClosed())) {
                conn.close();
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }


}


