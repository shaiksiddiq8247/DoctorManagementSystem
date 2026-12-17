package com.doctorapp.servlet;
import com.doctorapp.dao.PatientDAO; import com.doctorapp.model.Patient; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/patient-register") public class PatientRegisterServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  Patient p=new Patient();p.setName(q.getParameter("name"));p.setEmail(q.getParameter("email"));p.setPassword(q.getParameter("password"));p.setPhone(q.getParameter("phone"));
  try{new PatientDAO().register(p);q.setAttribute("message","Registration successful. Please login.");q.getRequestDispatcher("patient-login.jsp").forward(q,r);}
  catch(Exception e){q.setAttribute("error","Registration failed. Email may already be registered.");q.getRequestDispatcher("patient-register.jsp").forward(q,r);}
 }
}
