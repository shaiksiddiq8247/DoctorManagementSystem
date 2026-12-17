package com.doctorapp.servlet;
import com.doctorapp.dao.*; import com.doctorapp.model.Patient; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/patient-dashboard") public class PatientDashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  Patient p=(Patient)q.getSession().getAttribute("patient");if(p==null){r.sendRedirect("patient-login.jsp");return;}
  try{q.setAttribute("doctors",new DoctorDAO().getAll());q.setAttribute("appointments",new AppointmentDAO().getByPatient(p.getId()));q.getRequestDispatcher("patient-dashboard.jsp").forward(q,r);}
  catch(Exception e){throw new ServletException(e);}
 }
}
