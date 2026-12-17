package com.doctorapp.dao;
import com.doctorapp.util.DBConnection;
import java.sql.*;

public class AdminDAO {
    public boolean login(String username, String password) throws SQLException {
        String sql="SELECT id FROM admins WHERE username=? AND password=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,username); p.setString(2,password);
            try(ResultSet r=p.executeQuery()){return r.next();}
        }
    }
}
