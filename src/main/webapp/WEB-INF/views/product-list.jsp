<%--
  Created by IntelliJ IDEA.
  User: dinhlu2482
  Date: 21/4/26
  Time: 07:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sách sản phẩm theo danh mục</title>
</head>
<body>
    <h2>Kết quả tìm kiếm</h2>
    <p><strong>Thông báo:</strong> ${message}</p>
    <p><strong>Danh mục (Category):</strong> ${category}</p>
    <p><strong>Giới hạn hiển thị (Limit):</strong> ${limit}</p>
    
    <h3>Danh sách món ăn:</h3>
    <ul>
        <li>${productList}</li>
    </ul>
</body>
</html>
