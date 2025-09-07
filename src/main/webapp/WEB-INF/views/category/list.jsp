<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Danh sách Category</title>
  <style>
    body {
      font-family: "Segoe UI", Arial, sans-serif;
      background: #f8fafc;
      margin: 20px;
    }
    h2 {
      color: #1e293b;
      margin-bottom: 16px;
    }
    a.btn {
      display: inline-block;
      padding: 8px 14px;
      background: #4f46e5;
      color: #fff;
      font-weight: 500;
      border-radius: 6px;
      text-decoration: none;
      margin-bottom: 14px;
      transition: background 0.2s;
    }
    a.btn:hover {
      background: #3730a3;
    }
    table {
      width: 100%;
      border-collapse: collapse;
      background: #fff;
      border-radius: 8px;
      overflow: hidden;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
    }
    th, td {
      padding: 12px 15px;
      text-align: left;
    }
    th {
      background-color: #4f46e5;
      color: #fff;
      text-transform: uppercase;
      font-size: 13px;
      letter-spacing: 0.05em;
    }
    tr:nth-child(even) {
      background-color: #f9fafb;
    }
    tr:hover {
      background-color: #eef2ff;
    }
    .actions a {
      padding: 6px 10px;
      margin-right: 6px;
      border-radius: 4px;
      font-size: 13px;
      text-decoration: none;
      font-weight: 500;
    }
    .actions .edit {
      background: #3b82f6;
      color: #fff;
    }
    .actions .edit:hover {
      background: #2563eb;
    }
    .actions .del {
      background: #ef4444;
      color: #fff;
    }
    .actions .del:hover {
      background: #dc2626;
    }
  </style>
</head>
<body>
  <h2>Danh sách Category</h2>
  <a class="btn" href="${pageContext.request.contextPath}/category/create">+ Tạo mới</a>

  <table>
    <tr>
      <th>ID</th>
      <th>Tên</th>
      <th>Owner</th>
      <th>Action</th>
    </tr>
    <c:forEach var="c" items="${list}">
      <tr>
        <td>${c.id}</td>
        <td>${c.categoryname}</td>
        <td>${c.user.userid}</td>
        <td class="actions">
          <a class="edit" href="${pageContext.request.contextPath}/category/edit?id=${c.id}">Sửa</a>
          <a class="del" href="${pageContext.request.contextPath}/category/delete?id=${c.id}" onclick="return confirm('Xoá?')">Xoá</a>
        </td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>
