package blood1;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.Date;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");

        Cookie c = new Cookie("username", name);
        c.setMaxAge(24 * 60 * 60);

        response.addCookie(c);

        out.println("<html><body>");

        out.println("<h2>Donor Name Saved Successfully</h2>");

        out.println("<a href='WelcomeServlet'>Continue</a>");

        out.println("<hr>");
        out.println("Register Number: YOUR_REGISTER_NUMBER");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
