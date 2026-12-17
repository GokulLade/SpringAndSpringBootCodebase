<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<frm:form modelAttribute="student"> <!-- Here method tag is opt it will default take as POST and then action tag also take the URL as the form lunching URL -->
		<table >
			<tr> 
				<td>Student Name</td>
				<td><frm:input path="studName" /></td>
			</tr>
			<tr>
				<td>Student Age</td>
				<td><frm:input path="studAge" /></td>
			</tr>
			<tr>
				<td>Student Mark</td>
				<td><frm:input path="studMark" /></td>
			</tr>
			<tr>
				<td align="center"><input type="submit" value="Submit" /></td>
			</tr>
		</table>
	</frm:form>
</body>
</html>