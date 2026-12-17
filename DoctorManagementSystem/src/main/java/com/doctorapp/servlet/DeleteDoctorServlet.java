package com.doctorapp.servlet;
import com.doctorapp.dao.DoctorDAO; import javax.servlet.annotation.*; import javax.servlet.http.*; import javax.servlet.*; import java.io.IOException;
@WebServlet("/delete-doctor") public class DeleteDoctorServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  if(q.getSession().getAttribute("admin")==null){r.sendRedirect("admin-login.jsp");return;}
  try{new DoctorDAO().delete(Integer.parseInt(q.getParameter("id")));r.sendRedirect("doctors");}catch(Exception e){throw new ServletException(e);}
 }
}
