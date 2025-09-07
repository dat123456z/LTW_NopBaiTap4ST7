<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Admin · Dashboard</title>
  <style>
    :root{--bg:#0b1220;--fg:#e5e7eb;--muted:#94a3b8;--card:#0f172a;--border:#1f2937;--primary:#22c55e;--blue:#3b82f6;--red:#ef4444}
    *{box-sizing:border-box}
    body{margin:0;background:linear-gradient(180deg,#091022 0%,#0f172a 100%);color:var(--fg);font-family:"Segoe UI",Arial,sans-serif}
    .container{max-width:1120px;margin:0 auto;padding:24px}
    .header{display:flex;align-items:center;justify-content:space-between;gap:12px;margin-bottom:18px}
    .title{display:flex;gap:12px;align-items:center}
    h1{font-size:22px;margin:0}
    .badge{background:rgba(34,197,94,.14);color:var(--primary);border:1px solid rgba(34,197,94,.4);padding:4px 10px;border-radius:999px;font-weight:700;letter-spacing:.05em;text-transform:uppercase;font-size:12px}
    .actions{display:flex;gap:10px}
    .btn{display:inline-block;padding:10px 14px;border-radius:10px;text-decoration:none;font-weight:700}
    .btn.primary{background:var(--primary);color:#0b1220}
    .btn.blue{background:var(--blue);color:#0b1220}
    .btn.dark{background:#111827;color:var(--fg);border:1px solid var(--border)}
    .cards{display:grid;grid-template-columns:repeat(3,1fr);gap:14px;margin:6px 0 18px}
    .card{background:var(--card);border:1px solid var(--border);border-radius:14px;padding:16px}
    .label{color:var(--muted);font-size:13px}
    .value{font-size:28px;font-weight:800;margin-top:6px}
    .table-wrap{background:var(--card);border:1px solid var(--border);border-radius:14px;overflow:hidden}
    table{width:100%;border-collapse:collapse}
    thead th{padding:12px 14px;text-align:left;text-transform:uppercase;letter-spacing:.06em;color:var(--muted);background:#0b1220;border-bottom:1px solid var(--border);font-size:12px}
    tbody td{padding:12px 14px;border-bottom:1px solid var(--border)}
    tbody tr:hover{background:rgba(59,130,246,.08)}
    .pill{padding:4px 8px;border-radius:999px;background:#0b1220;border:1px solid var(--border)}
    .actions-row a{padding:6px 10px;border-radius:8px;text-decoration:none;font-weight:700;margin-right:6px}
    .actions-row .edit{background:var(--blue);color:#0b1220}
    .actions-row .del{background:var(--red);color:#0b1220}
  </style>
</head>
<body>
  <div class="container">
    <div class="header">
      <div class="title">
        <h1>Admin Dashboard</h1>
        <span class="badge">Role: Admin</span>
      </div>
      <div class="actions">
        <a class="btn dark" href="${pageContext.request.contextPath}/logout">Logout</a>
        <a class="btn primary" href="${pageContext.request.contextPath}/category/create">+ Tạo Category</a>
      </div>
    </div>

    <!-- đếm số category -->
    <c:set var="catCount" value="0"/>
    <c:forEach var="__x" items="${list}" varStatus="st">
      <c:set var="catCount" value="${st.count}"/>
    </c:forEach>

    <div class="cards">
      <div class="card"><div class="label">Tổng số Category</div><div class="value">${catCount}</div></div>
      <div class="card"><div class="label">Quyền hiện tại</div><div class="value">Admin</div></div>
      <div class="card"><div class="label">—</div><div class="value">—</div></div>
    </div>

    <div class="table-wrap">
      <table>
        <thead>
          <tr>
            <th style="width:90px;">ID</th>
            <th>Tên danh mục</th>
            <th style="width:160px;">Action</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="c" items="${list}">
            <tr>
              <td>${c.id}</td>
              <td><span class="pill">${c.categoryname}</span></td>
              <td class="actions-row">
                <a class="edit" href="${pageContext.request.contextPath}/category/edit?id=${c.id}">Sửa</a>
                <a class="del"  href="${pageContext.request.contextPath}/category/delete?id=${c.id}"
                   onclick="return confirm('Xoá danh mục #${c.id}?')">Xoá</a>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty list}">
            <tr><td colspan="3" style="text-align:center;padding:18px;color:#94a3b8">Chưa có danh mục nào.</td></tr>
          </c:if>
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>
