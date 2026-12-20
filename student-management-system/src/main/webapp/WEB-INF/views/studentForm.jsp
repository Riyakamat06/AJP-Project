<%@ include file="header.jspf" %>
<%-- Same page is used for Add (studentId = 0) and Edit (studentId > 0) --%>
<c:set var="isEdit" value="${student.studentId > 0}"/>
<h2>${isEdit ? 'Edit Student' : 'Add Student'}</h2>
<c:if test="${not empty error}"><p class="err"><c:out value="${error}"/></p></c:if>

<form method="post" action="${base}/admin/students/${isEdit ? 'update' : 'add'}">
  <c:if test="${isEdit}">
    <input type="hidden" name="studentId" value="${student.studentId}">
  </c:if>

  <label>Full Name</label>
  <input type="text" name="name" value="<c:out value='${student.name}'/>" required>

  <label>Age</label>
  <input type="number" name="age" min="15" max="100" value="<c:out value='${student.age > 0 ? student.age : ""}'/>" required>

  <label>Gender</label>
  <select name="gender" required>
    <option value="">-- Select --</option>
    <option value="Male"   ${student.gender == 'Male'   ? 'selected' : ''}>Male</option>
    <option value="Female" ${student.gender == 'Female' ? 'selected' : ''}>Female</option>
    <option value="Other"  ${student.gender == 'Other'  ? 'selected' : ''}>Other</option>
  </select>

  <label>Email</label>
  <input type="email" name="email" value="<c:out value='${student.email}'/>" required>

  <label>Mobile Number (10 digits)</label>
  <input type="text" name="mobile" maxlength="10" value="<c:out value='${student.mobile}'/>" required>

  <label>Course</label>
  <input type="text" name="course" value="<c:out value='${student.course}'/>" required>

  <label>Address</label>
  <textarea name="address" rows="3" required><c:out value="${student.address}"/></textarea>

  <%-- Username and password are only entered when adding a new student --%>
  <c:if test="${not isEdit}">
    <label>Username</label>
    <input type="text" name="username" value="<c:out value='${student.username}'/>" required>

    <label>Password (min 6 characters)</label>
    <input type="password" name="password" required>
  </c:if>

  <button type="submit">Save</button>
  <a class="btn" href="${base}/admin/students">Cancel</a>
</form>
<%@ include file="footer.jspf" %>
