package com.doctorapp.dao;

import com.doctorapp.model.Doctor;
import com.doctorapp.util.DBConnection;
import java.sql.*;
import java.util.*;

public class DoctorDAO {
    private Doctor map(ResultSet r) throws SQLException {
        Doctor d=new Doctor(); d.setId(r.getInt("id")); d.setName(r.getString("name"));
        d.setSpecialization(r.getString("specialization")); d.setQualification(r.getString("qualification"));
        d.setExperience(r.getInt("experience")); d.setConsultationFee(r.getDouble("consultation_fee"));
        d.setAvailability(r.getString("availability")); return d;
    }
    public List<Doctor> getAll() throws SQLException {
        List<Doctor> list=new ArrayList<>(); String sql="SELECT * FROM doctors ORDER BY id DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()){
            while(r.next()) list.add(map(r));
        } return list;
    }
    public void save(Doctor d) throws SQLException {
        String sql="INSERT INTO doctors(name,specialization,qualification,experience,consultation_fee,availability) VALUES(?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            set(p,d); p.executeUpdate();
        }
    }
    public void update(Doctor d) throws SQLException {
        String sql="UPDATE doctors SET name=?,specialization=?,qualification=?,experience=?,consultation_fee=?,availability=? WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            set(p,d); p.setInt(7,d.getId()); p.executeUpdate();
        }
    }
    private void set(PreparedStatement p, Doctor d) throws SQLException {
        p.setString(1,d.getName()); p.setString(2,d.getSpecialization()); p.setString(3,d.getQualification());
        p.setInt(4,d.getExperience()); p.setDouble(5,d.getConsultationFee()); p.setString(6,d.getAvailability());
    }
    public void delete(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM doctors WHERE id=?")){
            p.setInt(1,id); p.executeUpdate();
        }
    }
    public Doctor getById(int id) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM doctors WHERE id=?")){
            p.setInt(1,id); try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}
        }
    }
}
