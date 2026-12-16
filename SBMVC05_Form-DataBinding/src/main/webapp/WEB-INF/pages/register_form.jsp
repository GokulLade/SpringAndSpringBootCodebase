<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="register" method="POST">
		<table >
			<tr> 
				<td>Student Name</td>
				<td><input type="text" name="studName" /></td>
			</tr>
			<tr>
				<td>Student Age</td>
				<td><input type="number" name="studAge" /></td>
			</tr>
			<tr>
				<td>Student Mark</td>
				<td><input type="number" step="any" name="studMark" /></td>
			</tr>
			<tr>
				<td align="center"><input type="submit" value="Submit" /></td>
			</tr>
		</table>
	</form>
</body>
</html>