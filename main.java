
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class VulnerableServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        String username = request.getParameter("username");

        try {
            Connection con = Database.getConnection();
            Statement stmt = con.createStatement();

            String query = "SELECT * FROM users WHERE username = '"
                           + username + "'";

            stmt.executeQuery(query);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
