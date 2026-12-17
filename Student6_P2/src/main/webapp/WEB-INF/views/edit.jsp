<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Employee</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Edit Employee <c:out value="${employee.empId}"/></h1>
    <form class="box" action="employees" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="empId" value="${employee.empId}">
        <label>Name <input type="text" name="name" value="<c:out value='${employee.name}'/>" required></label>
        <label>Department <input type="text" name="department" value="<c:out value='${employee.department}'/>" required></label>
        <label>Email <input type="email" name="email" value="<c:out value='${employee.email}'/>" required></label>
        <label>Salary <input type="number" step="0.01" name="salary" value="${employee.salary}" required></label>
        <button type="submit">Update</button>
        <a class="button" href="employees">Cancel</a>
    </form>
</div>
</body>
</html>
