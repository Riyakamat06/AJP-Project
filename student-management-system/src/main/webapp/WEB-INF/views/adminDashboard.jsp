<%@ include file="header.jspf" %>
<h2>Administrator Dashboard</h2>
<p>Welcome, <b><c:out value="${sessionScope.username}"/></b>.</p>
<p>Total registered students: <b>${total}</b></p>
<a class="btn" href="${base}/admin/students">View Students</a>
<a class="btn" href="${base}/admin/students/add">Add Student</a>
<%@ include file="footer.jspf" %>
