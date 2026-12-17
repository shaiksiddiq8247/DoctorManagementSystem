package com.doctorapp.servlet;
import com.doctorapp.dao.AppointmentDAO; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/appointment-status") public class AppointmentStatusServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws ServletException,IOException{
  if(q.getSession().getAttribute("admin")==null){r.sendRedirect("admin-login.jsp");return;}
  try{String status=q.getParameter("status");if(!"APPROVED".equals(status)&&!"REJECTED".equals(status))throw new IllegalArgumentException("Invalid status");
   new AppointmentDAO().updateStatus(Integer.parseInt(q.getParameter("id")),status);r.sendRedirect("admin-dashboard");}catch(Exception e){throw new ServletException(e);}
 }
}
