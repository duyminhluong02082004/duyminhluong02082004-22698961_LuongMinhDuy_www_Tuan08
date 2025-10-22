<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>Danh sách điện thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container mt-3">
    <h2 class="text-center">DANH SÁCH ĐIỆN THOẠI</h2>

    <div class="d-flex justify-content-between my-3">
        <form class="d-flex" action="${pageContext.request.contextPath}/product/list" method="get">
            <input name="q" class="form-control me-2" placeholder="Tìm theo tên..." />
            <button class="btn btn-secondary" type="submit">Search</button>
        </form>
        <a href="${pageContext.request.contextPath}/product/add" class="btn btn-primary">Thêm mới</a>
    </div>

    <table class="table table-bordered">
        <thead class="table-dark">
        <tr>
            <th>Mã</th><th>Tên</th><th>Năm</th><th>Cấu hình</th><th>NCC</th><th>Hình</th><th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="p" items="${products}">
            <tr>
                <td>${p.madt}</td>
                <td>${p.tendt}</td>
                <td>${p.namsanxuat}</td>
                <td>${p.cauhinh}</td>
                <td><c:out value="${p.nhaCungCap != null ? p.nhaCungCap.tenncc : '' }"/></td>
                <td>
                    <c:if test="${not empty p.hinhanh}">
                        <img src="${pageContext.request.contextPath}/${p.hinhanh}" alt="img" style="height:60px"/>
                    </c:if>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/product/edit/${p.madt}" class="btn btn-sm btn-info">Sửa</a>
                    <a href="${pageContext.request.contextPath}/product/delete/${p.madt}" class="btn btn-sm btn-danger" onclick="return confirm('Xóa?')">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
