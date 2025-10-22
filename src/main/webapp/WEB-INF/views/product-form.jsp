<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>Form điện thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <script>
        function validateForm() {
            const year = document.getElementById('namsanxuat').value;
            if (!/^\d{4}$/.test(year)) {
                alert('Năm sản xuất phải là 4 chữ số');
                return false;
            }
            const cf = document.getElementById('cauhinh').value;
            if (cf.length > 255) {
                alert('Cấu hình không quá 255 ký tự');
                return false;
            }
            const fileInput = document.getElementById('imageFile');
            if (fileInput.value) {
                const allowed = /\.(png|jpe?g)$/i;
                if (!allowed.test(fileInput.value)) {
                    alert('Chỉ chấp nhận png, jpg, jpeg');
                    return false;
                }
            }
            return true;
        }
    </script>
</head>
<body>
<div class="container mt-3">
    <h3>${dienthoai.madt == null ? 'Thêm mới' : 'Cập nhật'} điện thoại</h3>

    <form action="${pageContext.request.contextPath}/product/save" method="post" enctype="multipart/form-data" onsubmit="return validateForm()">
        <input type="hidden" name="madt" value="${dienthoai.madt}" />
        <div class="mb-2">
            <label>Tên</label>
            <input type="text" name="tendt" class="form-control" value="${dienthoai.tendt}" required />
        </div>
        <div class="mb-2">
            <label>Năm sản xuất</label>
            <input id="namsanxuat" type="number" name="namsanxuat" class="form-control" value="${dienthoai.namsanxuat}" required />
        </div>
        <div class="mb-2">
            <label>Cấu hình</label>
            <input id="cauhinh" type="text" name="cauhinh" class="form-control" value="${dienthoai.cauhinh}" required maxlength="255" />
        </div>
        <div class="mb-2">
            <label>Nhà cung cấp</label>
            <select name="nhaCungCap.mancc" class="form-control" required>
                <option value="">-- Chọn NCC --</option>
                <c:forEach var="n" items="${nccs}">
                    <option value="${n.mancc}" ${n.mancc == (dienthoai.nhaCungCap != null ? dienthoai.nhaCungCap.mancc : 0) ? 'selected' : ''}>${n.tenncc}</option>
                </c:forEach>
            </select>
        </div>
        <div class="mb-2">
            <label>Hình ảnh (png/jpg)</label>
            <input id="imageFile" type="file" name="imageFile" accept=".png,.jpg,.jpeg" class="form-control"/>
            <c:if test="${not empty dienthoai.hinhanh}">
                <img src="${pageContext.request.contextPath}/${dienthoai.hinhanh}" style="height:80px;margin-top:8px"/>
            </c:if>
        </div>

        <div class="mt-3">
            <a href="${pageContext.request.contextPath}/product/list" class="btn btn-secondary">Back</a>
            <button type="submit" class="btn btn-primary">Save</button>
        </div>
    </form>
</div>
</body>
</html>
