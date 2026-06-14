package UserServelet;

import DBUtls.Users;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ShowSearchResultServlet", urlPatterns = {"/ShowSearchResultServlet"})
public class ShowSearchResultServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Search result</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h1>Search Result</h1>");

            String searchValue = request.getParameter("txtSearchValue");
            out.println("Your search value is: " + searchValue + "<br/>");

            List<Users> result = (List<Users>) request.getAttribute("SearchResult");

            if (result != null && !result.isEmpty()) {

                StringBuilder strResult = new StringBuilder();

                strResult.append("<table border='1'>");

                strResult.append("<thead>");
                strResult.append("<tr>");
                strResult.append("<th>No.</th>");
                strResult.append("<th>Username</th>");
                strResult.append("<th>Password</th>");
                strResult.append("<th>Lastname</th>");
                strResult.append("<th>Role</th>");
                strResult.append("<th></th>");
                strResult.append("</tr>");
                strResult.append("</thead>");

                strResult.append("<tbody>");

                int count = 0;

                for (Users user : result) {
                    strResult.append("<tr>");

                    strResult.append("<td>").append(++count).append("</td>");
                    strResult.append("<td>").append(user.getUserName()).append("</td>");
                    strResult.append("<td>").append(user.getPassword()).append("</td>");
                    strResult.append("<td>").append(user.getLastname()).append("</td>");
                    strResult.append("<td>").append(user.isIsAmin()).append("</td>");

                    strResult.append("<td>");
                    strResult.append("<a href='ProcessServlet?btAction=Remove&txtUsername=");
                    strResult.append(user.getUserName());
                    strResult.append("'>");
                    strResult.append("Delete");
                    strResult.append("</a>");
                    strResult.append("</td>");

                    strResult.append("</tr>");
                }

                strResult.append("</tbody>");
                strResult.append("</table>");

                out.println(strResult.toString());

            } else {
                out.println("<h3>No User is found.</h3>");
            }

            out.println("<a href='Search.html'>Back</a><br/>");

            out.println("</body>");
            out.println("</html>");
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