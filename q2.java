import java.sql.*;

class q1{
    public static void main(String[] args) {
    
        try{
            Class.forName("sun.jdbc.odbc.jdbc,odbcDriver");
            System.out.println("Got Driver");
            Connection con=DriverManager.getconnection("idbc:odbc:DBI");
            System.out.println("Got Connection");
            String q=create table student("the number,the name text, perc number");
            Statement st=con.create Statement();
            st.executeUpdate(q);
            st.close();
            con.close();
        }

        Catch(exception e){

        }
    }
}

import java.sql.*;
class q2{
    public static void main(String[] args) {
        
        try{
            Class.forName("sun.jdbc.odbc.jdbc,odbcDriver");
            System.out.println("Got Driver");
            Connection con=DriverManager.getconnection("idbc:odbc:DBI");
            System.out.println("Got Connection");
            String q="Insert into student values (2,chifuyu)"
            Statement st=con.createStatement();
            st.executeUpdate(q);
            st.close();
            con.close();
        }

        catch(Exception e){

        }
    }
}

