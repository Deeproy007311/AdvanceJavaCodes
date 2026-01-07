<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Update Student Record</h2>
	
	<form action="UpdateStudent" method="post">
		
		Student ID:
		<input type="text" name="id">
		
		Student Name:
		<input type="text" name="name">
		
		Student Course:
		<input type="text" name="course">
		
		Student Marks:
		<input type="text" name="marks">
		
		<input type="submit" value="Update">
	
	</form>

</body>
</html>