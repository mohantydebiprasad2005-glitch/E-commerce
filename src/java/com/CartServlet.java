package com;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("application/json");
        StringBuilder json = new StringBuilder();
        json.append("[");
        boolean first = true;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "SELECT c.id, p.name, p.price, c.quantity " +
                "FROM cart c JOIN products p ON c.product_id = p.id " +
                "WHERE c.user_id = 1")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                if (!first) json.append(",");
                json.append("{")
                    .append("\"id\":").append(rs.getInt("id")).append(",")
                    .append("\"name\":\"").append(escape(rs.getString("name"))).append("\",")
                    .append("\"price\":").append(rs.getDouble("price")).append(",")
                    .append("\"quantity\":").append(rs.getInt("quantity"))
                    .append("}");
                first = false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("application/json");

        String productId = req.getParameter("product_id");
        String quantity  = req.getParameter("quantity");

        if (productId == null || quantity == null) {
            res.getWriter().print("{\"status\":\"missing_parameters\"}");
            return;
        }

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO cart (user_id, product_id, quantity) VALUES (1, ?, ?)")) {

            ps.setInt(1, Integer.parseInt(productId));
            ps.setInt(2, Integer.parseInt(quantity));
            ps.executeUpdate();

            res.getWriter().print("{\"status\":\"added\"}");
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().print("{\"status\":\"error\"}");
        }
    }
    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}


