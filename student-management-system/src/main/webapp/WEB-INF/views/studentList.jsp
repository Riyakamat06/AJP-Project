<%@ include file="header.jspf" %>
<h2>All Students</h2>

<c:if test="${param.msg == 'added'}"><p class="ok">Student added successfully.</p></c:if>
<c:if test="${param.msg == 'updated'}"><p class="ok">Student updated successfully.</p></c:if>
<c:if test="${param.msg == 'deleted'}"><p class="ok">Student deleted successfully.</p></c:if>

<a class="btn" href="${base}/admin/students/add">Add Student</a>

<c:choose>
  <c:when test="${empty students}">
    <p>No students registered yet.</p>
  </c:when>
  <c:otherwise>
    <table>
      <tr><th>ID</th><th>Name</th><th>Course</th><th>Email</th><th>Mobile</th><th>Actions</th></tr>
      <c:forEach var="s" items="${students}">
        <tr>
          <td>${s.studentId}</td>
          <td><c:out value="${s.name}"/></td>
          <td><c:out value="${s.course}"/></td>
          <td><c:out value="${s.email}"/></td>
          <td><c:out value="${s.mobile}"/></td>
          <td>
            <a href="${base}/admin/students/view/${s.studentId}">View</a> |
            <a href="${base}/admin/students/edit/${s.studentId}">Edit</a> |
            <form method="post" action="${base}/admin/students/delete/${s.studentId}"
                  style="display:inline" onsubmit="return confirm('Delete this student?');">
              <button type="submit" style="padding:2px 8px;margin:0">Delete</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:otherwise>
</c:choose>
<%@ include file="footer.jspf" %>
