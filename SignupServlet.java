
package blood1;

import java.io.*;
import java.util.Date;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        boolean result = dao.register(u);

        out.println("<html><body>");

        if (result) {

            out.println("<h2>Sign-up successful</h2>");

            out.println("<a href='login.html'>Login Here</a>");

        } else {

            out.println("<h2>Username already exists</h2>");

            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");

        out.println("Register Number: YOUR_REGISTER_NUMBER");

        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
