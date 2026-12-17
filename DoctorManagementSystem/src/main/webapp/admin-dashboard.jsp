<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.*,com.doctorapp.model.*" %>
<!DOCTYPE html><html><head><title>Admin Dashboard</title><link rel="stylesheet" href="style.css"></head><body><div class="container"><nav><a href="index.jsp">Home</a><a href="doctors">Manage Doctors</a><a href="admin-logout">Logout</a></nav><h1>Admin Dashboard</h1>
<h2>Doctors</h2>
<p><a class="btn" href="doctors">Add / Manage Doctors</a></p>
<h2>Appointment Requests</h2>
<table>
<tr>
<th>ID</th>
<th>Patient</th>
<th>Doctor</th>
<th>Date</th>
<th>Time</th>
<th>Reason</th>
<th>Status</th>
<th>Update</th>
</tr>
<% List<Appointment> as=(List<Appointment>)request.getAttribute("appointments"); if(as!=null) for(Appointment a:as){ %><tr><td><%=a.getId()%></td><td><%=a.getPatientName()%></td><td><%=a.getDoctorName()%></td><td><%=a.getAppointmentDate()%></td><td><%=a.getAppointmentTime()%></td><td><%=a.getReason()%></td><td><%=a.getStatus()%></td><td><form action="appointment-status" method="post" class="inline"><input type="hidden" name="id" value="<%=a.getId()%>"><button name="status" value="APPROVED">Approve</button><button class="danger-btn" name="status" value="REJECTED">Reject</button></form></td></tr><% } %></table></div></body></html>