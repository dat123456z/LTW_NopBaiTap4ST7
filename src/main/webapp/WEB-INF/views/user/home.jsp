<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Home</title>
  <style>
    body {
      font-family: "Segoe UI", Arial, sans-serif;
      background-color: #f8fafc;
      margin: 20px;
    }
    h2 {
      color: #1e293b;
    }
    a.btn {
      display: inline-block;
      padding: 8px 16px;
      margin: 12px 0;
      background: #4f46e5;
      color: #fff;
      font-weight: 500;
      border-radius: 6px;
      text-decoration: none;
      transition: background 0.2s ease;
    }
    a.btn:hover {
      background: #3730a3;
    }
    table {
      width: 100%;
      border-collapse: collapse;
      margin-top: 10px;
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
    td {
      color: #334155;
    }
  </style>
</head>
<body>
 <h2 style="display:flex; justify-content:space-between; align-items:center;">
  Home
  <a class="btn" href="${pageContext.request.contextPath}/logout">Logout</a>
</h2>
<a class="btn" href="${pageContext.request.contextPath}/category/list">Quản lý Category</a>

  <table>
    <tr>
      <th>ID</th>
      <th>Tên danh mục</th>
      <th>Chủ sở hữu</th>
    </tr>
    <c:forEach var="c" items="${list}">
      <tr>
        <td>${c.id}</td>
        <td>${c.categoryname}</td>
        <td>${c.user.userid}</td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>
