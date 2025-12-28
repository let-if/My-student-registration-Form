package student.registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Input: Accept Student Name, Email, and Year [cite: 3]
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        int year = Integer.parseInt(request.getParameter("year"));

        try {
            // Action: Connects to database and inserts record [cite: 4, 9]
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students (name, email, year) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, year);
            
            ps.executeUpdate();
            con.close();
            
            // Redirect to view all students after successful registration
            response.sendRedirect("show_all");
        } catch (Exception e) {
             System.out.println(e.getMessage());
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
