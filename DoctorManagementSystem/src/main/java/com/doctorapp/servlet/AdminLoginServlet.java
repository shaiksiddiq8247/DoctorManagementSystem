package com.doctorapp.servlet;
import com.doctorapp.dao.AdminDAO; import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.IOException;
@WebServlet("/admin-login")
public class AdminLoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
  try{if(new AdminDAO().login(req.getParameter("username"),req.getParameter("password"))){req.getSession().setAttribute("admin","yes");res.sendRedirect("admin-dashboard");}
  else{req.setAttribute("error","Invalid admin username or password");req.getRequestDispatcher("admin-login.jsp").forward(req,res);}}
  catch(Exception e){throw new ServletException(e);}
 }
}
