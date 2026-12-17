package com.doctorapp.servlet;
import javax.servlet.annotation.*; import javax.servlet.http.*; import java.io.IOException;
@WebServlet("/patient-logout") public class PatientLogoutServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException{q.getSession().invalidate();r.sendRedirect("index.jsp");}
}
