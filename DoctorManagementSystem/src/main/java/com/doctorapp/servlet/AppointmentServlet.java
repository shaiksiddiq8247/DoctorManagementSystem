package com.doctorapp.servlet;
import com.doctorapp.dao.AppointmentDAO; import com.doctorapp.model.*; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/book-appointment") public class AppointmentServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  Patient patient=(Patient)q.getSession().getAttribute("patient");if(patient==null){r.sendRedirect("patient-login.jsp");return;}
  try{Appointment a=new Appointment();a.setPatientId(patient.getId());a.setDoctorId(Integer.parseInt(q.getParameter("doctorId")));
   a.setAppointmentDate(q.getParameter("date"));a.setAppointmentTime(q.getParameter("time"));a.setReason(q.getParameter("reason"));
   new AppointmentDAO().book(a);r.sendRedirect("patient-dashboard");}catch(Exception e){throw new ServletException(e);}
 }
}
