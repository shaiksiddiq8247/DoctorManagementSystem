package com.doctorapp.servlet;
import com.doctorapp.dao.PatientDAO; import com.doctorapp.model.Patient; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/patient-login") public class PatientLoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  try{Patient p=new PatientDAO().login(q.getParameter("email"),q.getParameter("password"));if(p!=null){q.getSession().setAttribute("patient",p);r.sendRedirect("patient-dashboard");}
   else{q.setAttribute("error","Invalid email or password");q.getRequestDispatcher("patient-login.jsp").forward(q,r);}}
  catch(Exception e){throw new ServletException(e);}
 }
}
