package com.doctorapp.dao;
import com.doctorapp.model.Appointment;
import com.doctorapp.util.DBConnection;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class AppointmentDAO {
    public void book(Appointment a) throws SQLException {
        String sql="INSERT INTO appointments(patient_id,doctor_id,appointment_date,appointment_time,reason) VALUES(?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setInt(1,a.getPatientId()); p.setInt(2,a.getDoctorId()); p.setDate(3,Date.valueOf(a.getAppointmentDate()));
            p.setString(4,a.getAppointmentTime()); p.setString(5,a.getReason()); p.executeUpdate();
        }
    }
    public List<Appointment> getAll() throws SQLException {
        List<Appointment> list=new ArrayList<>();
        String sql="SELECT a.*,p.name patient_name,d.name doctor_name FROM appointments a JOIN patients p ON a.patient_id=p.id JOIN doctors d ON a.doctor_id=d.id ORDER BY a.id DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()){
            while(r.next()){ Appointment a=new Appointment(); a.setId(r.getInt("id")); a.setPatientName(r.getString("patient_name"));
                a.setDoctorName(r.getString("doctor_name")); a.setAppointmentDate(r.getString("appointment_date"));
                a.setAppointmentTime(r.getString("appointment_time")); a.setReason(r.getString("reason")); a.setStatus(r.getString("status")); list.add(a);}
        } return list;
    }
    public List<Appointment> getByPatient(int patientId) throws SQLException {
        List<Appointment> list=new ArrayList<>();
        String sql="SELECT a.*,d.name doctor_name FROM appointments a JOIN doctors d ON a.doctor_id=d.id WHERE a.patient_id=? ORDER BY a.id DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setInt(1,patientId); try(ResultSet r=p.executeQuery()){while(r.next()){Appointment a=new Appointment(); a.setId(r.getInt("id"));
                a.setDoctorName(r.getString("doctor_name")); a.setAppointmentDate(r.getString("appointment_date")); a.setAppointmentTime(r.getString("appointment_time"));
                a.setReason(r.getString("reason")); a.setStatus(r.getString("status")); list.add(a);}}
        } return list;
    }
    public void updateStatus(int id,String status) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("UPDATE appointments SET status=? WHERE id=?")){
            p.setString(1,status); p.setInt(2,id); p.executeUpdate();
        }
    }
}
