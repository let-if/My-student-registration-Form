<%@page import="java.util.List"%>
<%@page import="student.registration.Student"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registered Students</title>
    <style>
        body { font-family: Arial; margin: 50px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #007bff; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>
</head>
<body>
    <h2>All Registered Students</h2>
    
    <table>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Year</th>
        </tr>
        <%
            // This gets the list we sent from the ShowAllServlet
            List<Student> students = (List<Student>) request.getAttribute("studentList");
            if (students != null) {
                for (Student s : students) {
        %>
        <tr>
            <td><%= s.getName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getYear() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <br>
    <a href="index.html">Back to Registration</a>
</body>
</html>
