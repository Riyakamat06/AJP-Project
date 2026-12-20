<%@ include file="header.jspf" %>
<h2>Login</h2>

<c:if test="${param.msg == 'registered'}"><p class="ok">Registration successful. Please login.</p></c:if>
<c:if test="${param.msg == 'loggedout'}"><p class="ok">You have been logged out.</p></c:if>
<c:if test="${not empty error}"><p class="err"><c:out value="${error}"/></p></c:if>

<form method="post" action="${base}/login">
  <label>Login as</label>
  <input type="radio" name="role" value="STUDENT" checked> Student
  <input type="radio" name="role" value="ADMIN"> Administrator

  <label>Username</label>
  <input type="text" name="username" required>

  <label>Password</label>
  <input type="password" name="password" required>

  <button type="submit">Login</button>
</form>
<p>New student? <a href="${base}/register">Register here</a></p>
<%@ include file="footer.jspf" %>
