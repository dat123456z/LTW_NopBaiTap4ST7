<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Manager · Home</title>
  <style>
    :root{--bg:#0b1220;--fg:#e5e7eb;--muted:#94a3b8;--card:#0f172a;--border:#1f2937}
    *{box-sizing:border-box}
    body{margin:0;background:linear-gradient(180deg,#091022 0%,#0f172a 100%);color:var(--fg);font-family:"Segoe UI",Arial,sans-serif}
    .container{max-width:1120px;margin:0 auto;padding:24px}
    .header{display:flex;align-items:center;justify-content:space-between;gap:12px;margin-bottom:18px}
    .badge{background:rgba(59,130,246,.15);color:#93c5fd;border:1px solid rgba(59,130,246,.4);padding:4px 10px;border-radius:999px;font-weight:700;letter-spacing:.05em;text-transform:uppercase;font-size:12px}
    .btn{display:inline-block;padding:10px 14px;border-radius:10px;text-decoration:none;font-weight:700;background:#111827;color:var(--fg);border:1px solid var(--border)}
    .table-wrap{background:var(--card);border:1px solid var(--border);border-radius:14px;overflow:hidden}
    table{width:100%;border-collapse:collapse}
    thead th{padding:12px 14px;text-align:left;text-transform:uppercase;letter-spacing:.06em;color:var(--muted);background:#0b1220;border-bottom:1px solid var(--border);font-size:12px}
    tbody td{padding:12px 14px;border-bottom:1px solid var(--border)}
    tbody tr:hover{background:rgba(59,130,246,.08)}
    .pill{padding:4px 8px;border-radius:999px;background:#0b1220;border:1px solid var(--border)}
  </style>
</head>
<body>
  <div class="container">
    <div class="header">
      <h1 style="margin:0">Manager Home</h1>
      <div>
        <span class="badge">Role: Manager</span>
        <a class="btn" href="${pageContext.request.contextPath}/logout">Logout</a>
      </div>
    </div>

    <!-- đếm số category -->
    <c:set var="catCount" value="0"/>
    <c:forEach var="__x" items="${list}" varStatus="st">
      <c:set var="catCount" value="${st.count}"/>
    </c:forEach>

    <p style="color:#94a3b8;margin:0 0 12px 0">Danh mục của bạn: <b>${catCount}</b></p>

    <div class="table-wrap">
      <table>
        <thead>
          <tr>
            <th style="width:90px;">ID</th>
            <th>Tên danh mục</th>
            <th style="width:160px;">Owner (ID)</th>
            <th style="width:200px;">Owner Username</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="c" items="${list}">
            <tr>
              <td>${c.id}</td>
              <td><span class="pill">${c.categoryname}</span></td>
              <td>${c.user.userid}</td>
              <td>${c.user.username}</td>
            </tr>
          </c:forEach>
          <c:if test="${empty list}">
            <tr><td colspan="4" style="text-align:center;padding:18px;color:#94a3b8">Chưa có danh mục nào.</td></tr>
          </c:if>
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>
