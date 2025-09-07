<%@ page contentType="text/html; charset=UTF-8" %>
<h2>Đăng nhập</h2>
<p style="color:red">${error}</p>
<form method="post" action="${pageContext.request.contextPath}/login">
  <input name="username" placeholder="Username">
  <input name="password" type="password" placeholder="Password">
  <button>Login</button>
</form>
