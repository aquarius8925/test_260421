<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>사원목록조회</title>
<style>
    table {
        width: 800px;
    }
</style>
</head>
<body>
    <table border="1">
        <tr>
            <td>사원번호</td>
            <td>사원명</td>
            <td>직급</td>
            <td>상관번호</td>
            <td>입사일자</td>
            <td>급여</td>
            <td>커미션</td>
            <td>부서번호</td>
        </tr>
        <c:forEach var="emp" items="${empList}">
            <tr>
                <td>${emp.empno}</td>
                <td>${emp.ename}</td>
                <td>${emp.job}</td>
                <td>${emp.mgr == null ? "null" : emp.mgr}</td>
                <td>${emp.hiredate}</td>
                <td><fmt:formatNumber value="${emp.sal}" pattern="#.##" /></td>
                <td>${emp.comm == null ? "null" : emp.comm}</td>
                <td>${emp.deptno}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>