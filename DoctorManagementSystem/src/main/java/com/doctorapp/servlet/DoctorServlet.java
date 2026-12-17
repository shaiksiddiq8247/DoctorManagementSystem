package com.doctorapp.servlet;
import com.doctorapp.dao.DoctorDAO; import com.doctorapp.model.Doctor;
import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/doctors") public class DoctorServlet extends HttpServlet {
 private boolean admin(HttpServletRequest q,HttpServletResponse r)throws IOException{if(q.getSession().getAttribute("admin")==null){r.sendRedirect("admin-login.jsp");return false;}return true;}
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  if(!admin(q,r))return; try{q.setAttribute("doctors",new DoctorDAO().getAll());q.getRequestDispatcher("doctors.jsp").forward(q,r);}catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  if(!admin(q,r))return; try{Doctor d=new Doctor();d.setName(q.getParameter("name"));d.setSpecialization(q.getParameter("specialization"));
   d.setQualification(q.getParameter("qualification"));d.setExperience(Integer.parseInt(q.getParameter("experience")));
   d.setConsultationFee(Double.parseDouble(q.getParameter("fee")));d.setAvailability(q.getParameter("availability"));
   String id=q.getParameter("id"); if(id==null||id.isEmpty())new DoctorDAO().save(d);else{d.setId(Integer.parseInt(id));new DoctorDAO().update(d);}
   r.sendRedirect("doctors");}catch(Exception e){throw new ServletException(e);}
 }
}
