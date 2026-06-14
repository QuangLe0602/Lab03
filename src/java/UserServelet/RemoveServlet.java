package UserServelet;

import DBUtls.UserDAO_Delete;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RemoveServlet", urlPatterns = {"/RemoveServlet"})
public class RemoveServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {
            String userName = request.getParameter("txtUsername");

            if (userName != null && !userName.trim().isEmpty()) {

                UserDAO_Delete userDao = new UserDAO_Delete();

                if (userDao.deleteUser(userName) == true) {
                    out.println(userName + " has been deleted successfully.<br/>");
                } else {
                    out.println("Something went wrong.<br/>");
                }

            } else {
                out.println("Username is empty.<br/>");
            }

            out.println("<a href='search.html'>Back to search</a><br/>");

        } catch (Exception ex) {
            out.println("ERROR: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            out.close();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}