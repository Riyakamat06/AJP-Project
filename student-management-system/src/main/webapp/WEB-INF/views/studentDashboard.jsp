<%@ include file="header.jspf" %>
<h2>Student Dashboard</h2>
<p>Welcome, <b><c:out value="${student.name}"/></b>!</p>
<p>Student ID: ${student.studentId} &nbsp;|&nbsp; Course: <c:out value="${student.course}"/></p>
<a class="btn" href="${base}/student/profile">View / Update My Profile</a>
<%@ include file="footer.jspf" %>
