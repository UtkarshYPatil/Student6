<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Directory</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Employee Directory</h1>
    <c:if test="${not empty message}"><p class="success"><c:out value="${message}"/></p></c:if>
    <c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>

    <form class="box" action="employees" method="post">
        <h2>Add Employee</h2>
        <input type="hidden" name="action" value="add">
        <label>Employee ID <input type="number" name="empId" required></label>
        <label>Name <input type="text" name="name" required></label>
        <label>Department <input type="text" name="department" required></label>
        <label>Email <input type="email" name="email" required></label>
        <label>Salary <input type="number" step="0.01" name="salary" required></label>
        <button type="submit">Add</button>
    </form>

    <form class="box" action="employees" method="get">
        <label>Search by Employee ID <input type="number" name="searchId"></label>
        <button type="submit">Search</button>
        <a class="button" href="employees">Show all</a>
    </form>

    <table>
        <tr><th>ID</th><th>Name</th><th>Department</th><th>Email</th><th>Salary</th><th>Actions</th></tr>
        <c:forEach var="e" items="${employees}">
            <tr>
                <td><c:out value="${e.empId}"/></td>
                <td><c:out value="${e.name}"/></td>
                <td><c:out value="${e.department}"/></td>
                <td><c:out value="${e.email}"/></td>
                <td><c:out value="${e.salary}"/></td>
                <td>
                    <a href="employees?editId=${e.empId}">Edit</a>
                    <form action="employees" method="post" style="display:inline">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="empId" value="${e.empId}">
                        <button type="submit" style="margin:0;padding:4px 10px">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
    <c:if test="${empty employees}"><p>No employees to show.</p></c:if>
</div>
</body>
</html>
