/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Employee;

import database.pckg.myapp.Database;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/empleados")
public class getEmpresaServlt extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            out.println("<html>");
            out.println("<head><title>Lista de Empleados</title></head>");
            out.println("<body>");
            out.println("<h2>Lista de Empleados</h2>");

            Connection conn = Database.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM empleados");

            boolean hayDatos = false;

            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Nombre</th><th>Departamento</th></tr>");

            while (rs.next()) {
                hayDatos = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("nombre") + "</td>");
                out.println("<td>" + rs.getString("departamento") + "</td>");
                out.println("</tr>");
            }

            if (!hayDatos) {
                out.println("<tr><td colspan='3'>No hay registros</td></tr>");
            }

            out.println("</table>");

            rs.close();
            stmt.close();
            conn.close();

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
