
package blood1;

import java.io.*;
import java.util.Date;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        boolean result = dao.login(username, password);

        if (result) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Blood Bank Login</h2>");

            out.println("<h3 style='color:red'>");
            out.println("Invalid username or password");
            out.println("</h3>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: ");
            out.println("<input type='text' name='username' required><br><br>");

            out.println("Password: ");
            out.println("<input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");

            out.println("</form>");

            out.println("<hr>");

            out.println("Register Number: YOUR_REGISTER_NUMBER");

            out.println("<br>Server Time: " + new Date());

            out.println("</body></html>");
        }
    }
}
