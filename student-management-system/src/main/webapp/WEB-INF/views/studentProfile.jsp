<%@ include file="header.jspf" %>
<h2>My Profile</h2>
<c:if test="${param.msg == 'updated'}"><p class="ok">Profile updated successfully.</p></c:if>
<c:if test="${not empty error}"><p class="err"><c:out value="${error}"/></p></c:if>

<table>
  <tr><th>Student ID</th><td>${student.studentId}</td></tr>
  <tr><th>Name</th><td><c:out value="${student.name}"/></td></tr>
  <tr><th>Age</th><td>${student.age}</td></tr>
  <tr><th>Gender</th><td><c:out value="${student.gender}"/></td></tr>
  <tr><th>Email</th><td><c:out value="${student.email}"/></td></tr>
  <tr><th>Course</th><td><c:out value="${student.course}"/></td></tr>
  <tr><th>Username</th><td><c:out value="${student.username}"/></td></tr>
  <tr><th>Mobile</th><td><c:out value="${student.mobile}"/></td></tr>
  <tr><th>Address</th><td><c:out value="${student.address}"/></td></tr>
</table>

<h3>Update Contact Details</h3>
<p>You can change only your mobile number and address.</p>
<form method="post" action="${base}/student/profile/update">
  <label>Mobile Number (10 digits)</label>
  <input type="text" name="mobile" maxlength="10" value="<c:out value='${student.mobile}'/>" required>

  <label>Address</label>
  <textarea name="address" rows="3" required><c:out value="${student.address}"/></textarea>

  <button type="submit">Update</button>
</form>
<%@ include file="footer.jspf" %>
