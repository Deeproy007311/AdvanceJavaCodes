<%@ page import="java.sql.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Students Table</title>
<style>
table { border-collapse: collapse; width: 60%; margin: 20px auto; }
th, td { border: 1px solid #444; padding: 10px; text-align: center; }
th { background: #f0f0f0; font-weight: bold; }
h2 { text-align: center; }
</style>
</head>
<body>

<h2>Student Details</h2>

<%
Connection con = null;
Statement st = null;
ResultSet rs = null;

try {
    // Load MySQL JDBC Driver
    Class.forName("com.mysql.cj.jdbc.Driver");

    // Connect to MySQL database deep_db
    con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/deep_db", // database URL
        "root", // replace with your MySQL username
        "Deep@2003" // replace with your MySQL password
    );

    String query = "SELECT id, name, course, marks FROM students";
    st = con.createStatement();
    rs = st.executeQuery(query);
%>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Course</th>
    <th>Marks</th>
</tr>

<%
    while(rs.next()) {
%>
<tr>
    <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getString("course") %></td>
    <td><%= rs.getInt("marks") %></td>
</tr>
<%
    }
%>
</table>

<%
} catch(Exception e) {
    out.println("Error: " + e.getMessage());
} finally {
    if(rs != null) rs.close();
    if(st != null) st.close();
    if(con != null) con.close();
}
%>

</body>
</html>
