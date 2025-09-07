<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>${empty c ? 'Tạo Category' : 'Sửa Category'}</title>
  <style>
    body {
      font-family: "Segoe UI", Arial, sans-serif;
      background: #f4f6f9;
      margin: 0;
      padding: 40px;
      display: flex;
      justify-content: center;
    }
    .form-box {
      background: #fff;
      padding: 28px;
      border-radius: 10px;
      box-shadow: 0 4px 12px rgba(0,0,0,0.1);
      width: 400px;
    }
    h2 {
      margin-top: 0;
      color: #2c3e50;
      text-align: center;
    }
    .form-group {
      margin-bottom: 18px;
    }
    label {
      display: block;
      margin-bottom: 6px;
      font-weight: 500;
      color: #374151;
    }
    input[type="text"] {
      width: 100%;
      padding: 10px 12px;
      border: 1px solid #d1d5db;
      border-radius: 6px;
      font-size: 14px;
      transition: border-color .2s;
    }
    input[type="text"]:focus {
      border-color: #3498db;
      outline: none;
    }
    .btn {
      display: inline-block;
      padding: 10px 16px;
      background: #3498db;
      color: #fff;
      font-weight: 600;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      transition: background .2s;
      width: 100%;
    }
    .btn:hover {
      background: #2980b9;
    }
  </style>
</head>
<body>
  <div class="form-box">
    <h2>${empty c ? 'Tạo Category' : 'Sửa Category'}</h2>
    <form method="post" action="${pageContext.request.contextPath}${empty c ? '/category/store' : '/category/update'}">
      <c:if test="${not empty c}">
        <input type="hidden" name="id" value="${c.id}">
      </c:if>

      <div class="form-group">
        <label for="categoryname">Tên Category</label>
        <input type="text" id="categoryname" name="categoryname" 
               value="${c.categoryname}" placeholder="Nhập tên category">
      </div>

      <button class="btn" type="submit">Lưu</button>
    </form>
  </div>
</body>
</html>
