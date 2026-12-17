package com.doctorapp.servlet;
import com.doctorapp.dao.*; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/admin-dashboard") public class AdminDashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  if(q.getSession().getAttribute("admin")==null){r.sendRedirect("admin-login.jsp");return;}
  try{q.setAttribute("doctors",new DoctorDAO().getAll());q.setAttribute("appointments",new AppointmentDAO().getAll());q.getRequestDispatcher("admin-dashboard.jsp").forward(q,r);}
  catch(Exception e){throw new ServletException(e);}
 }
}
