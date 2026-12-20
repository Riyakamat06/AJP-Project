<%@ include file="header.jspf" %>
<h2>Student Details</h2>
<table>
  <tr><th>Student ID</th><td>${student.studentId}</td></tr>
  <tr><th>Name</th><td><c:out value="${student.name}"/></td></tr>
  <tr><th>Age</th><td>${student.age}</td></tr>
  <tr><th>Gender</th><td><c:out value="${student.gender}"/></td></tr>
  <tr><th>Email</th><td><c:out value="${student.email}"/></td></tr>
  <tr><th>Mobile</th><td><c:out value="${student.mobile}"/></td></tr>
  <tr><th>Course</th><td><c:out value="${student.course}"/></td></tr>
  <tr><th>Address</th><td><c:out value="${student.address}"/></td></tr>
  <tr><th>Username</th><td><c:out value="${student.username}"/></td></tr>
</table>
<a class="btn" href="${base}/admin/students/edit/${student.studentId}">Edit</a>
<a class="btn" href="${base}/admin/students">Back to list</a>
<%@ include file="footer.jspf" %>
