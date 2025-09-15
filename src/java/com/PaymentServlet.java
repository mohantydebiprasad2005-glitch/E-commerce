import com.DBUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class PaymentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String total = req.getParameter("total");
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
               "INSERT INTO orders(user_id,total) VALUES(1,?)");
            ps.setBigDecimal(1,new java.math.BigDecimal(total));
            ps.executeUpdate();
            con.createStatement().execute("DELETE FROM cart WHERE user_id=1");
            res.getWriter().print("{\"status\":\"success\"}");
        } catch(Exception e){
            res.getWriter().print("{\"status\":\"error\"}");
        }
    }
}

