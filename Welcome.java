
package blood1;

import java.io.*;
import java.util.*;
import java.util.Date;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/Welcome")
public class Welcome extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username =
            (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        out.println("<html><body>");

        out.println("<h2>Welcome, " + username + "!</h2>");

        out.println("<h3 style='color:green'>Login successful</h3>");

        out.println("<h3>Registered Blood Bank Users</h3>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");

            out.println("<td>" + u.getUsername() + "</td>");

            out.println("<td>" + u.getEmail() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");

        out.println("Register Number: YOUR_REGISTER_NUMBER");

        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
