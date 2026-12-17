package com.doctorapp.dao;
import com.doctorapp.model.Patient;
import com.doctorapp.util.DBConnection;
import java.sql.*;

public class PatientDAO {
    public boolean register(Patient p) throws SQLException {
        String sql="INSERT INTO patients(name,email,password,phone) VALUES(?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement s=c.prepareStatement(sql)){
            s.setString(1,p.getName()); s.setString(2,p.getEmail()); s.setString(3,p.getPassword()); s.setString(4,p.getPhone());
            return s.executeUpdate()==1;
        }
    }
    public Patient login(String email,String password) throws SQLException {
        String sql="SELECT * FROM patients WHERE email=? AND password=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement s=c.prepareStatement(sql)){
            s.setString(1,email); s.setString(2,password); try(ResultSet r=s.executeQuery()){
                if(!r.next()) return null; Patient p=new Patient(); p.setId(r.getInt("id")); p.setName(r.getString("name"));
                p.setEmail(r.getString("email")); p.setPhone(r.getString("phone")); return p;
            }
        }
    }
}
