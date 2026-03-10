<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sach</title>
</head>
<body>
<h1>Them phieu giam gia</h1>
<form action="${pageContext.request.contextPath}/phieuGiamGia/add" method="post">
    <p>ID: <input type="number" name="id"></p>
    <p>Ma: <input type="text" name="ma"></p>
    <p>Loai phieu giam gia:
        <select name="loaiPhieuId" id="" required>
            <option value="">--Chon loai phieu--</option>
            <c:forEach var="lpgg" items="${listLoaiPGG}">
                <option value="${lpgg.id}">${lpgg.tenLoai}</option>
            </c:forEach>
        </select></p>
    <p>Ten: <input type="text" name="ten"></p>
    <p>So luong: <input type="number" name="soLuong"></p>
    <button>Add</button>
</form>

<h1>Danh sach phieu giam gia</h1>
<form action="/phieuGiamGia/search" method="get">
    Ten: <input type="text" name="ten">
    <button>search</button>
</form>

<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>ma</th>
        <th>ten</th>
        <th>so luong</th>
        <th>ma loai phieu</th>
        <th>ten loai phieu</th>
        <th>hanh dong</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="pgg" items="${listPhieuGiamGia}">
        <tr>
            <td>${pgg.id}</td>
            <td>${pgg.ma}</td>
            <td>${pgg.ten}</td>
            <td>${pgg.soLuong}</td>
            <td>${pgg.loaiPhieuGiamGia.maLoai}</td>
            <td>${pgg.loaiPhieuGiamGia.tenLoai}</td>
            <td><a href="/phieuGiamGia/remove?id=${pgg.id}">Remove</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
