package UserServelet;

import DBUtls.UserDAO_Search;
import DBUtls.Users;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "SearchServlet", urlPatterns = {"/SearchServlet"})
public class SearchServlet extends HttpServlet {

    private final String searchPage = "Search.html";
    private final String showSearchResultServlet = "ShowSearchResultServlet";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = searchPage;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String searchValue = request.getParameter("txtSearchValue");

        try {
            if (searchValue != null && !searchValue.trim().isEmpty()) {

                UserDAO_Search userDao = new UserDAO_Search();

                List<Users> userList = userDao.searchUserByLastName(searchValue);

                request.setAttribute("SearchResult", userList);

                url = showSearchResultServlet;
            }
        } catch (Exception ex) {
            out.println("ERROR: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward(request, response);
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