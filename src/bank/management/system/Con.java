package bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Con {

        Connection Connection;
        Statement statement;
    public Con(){
        try{
            Connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","aditimysql@2025");
            statement = Connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
