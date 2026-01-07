package com.codegnan.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.dto.CricketPlayer;
import com.codegnan.service.CricketPlayerService;
import com.codegnan.service.CricketPlayerServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class ControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    CricketPlayerService service = new CricketPlayerServiceImpl();

    // ================= GET =================
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // ✅ LIST PLAYERS
        if (uri.endsWith("list.do")) {

            List<CricketPlayer> list = service.getAllPlayers();

            out.println("<html><body style='font-family:Arial;background:#0b1c2d;color:white'>");
            out.println("<center><h2 style='color:#1e90ff'>📋 Cricket Players</h2>");

            if (list.isEmpty()) {
                out.println("<h3>No players found</h3>");
            } else {
                out.println("<table border='1' cellpadding='10'>");
                out.println("<tr><th>ID</th><th>Name</th><th>Role</th><th>Matches</th><th>Runs</th><th>Wickets</th></tr>");

                for (CricketPlayer p : list) {
                    out.println("<tr>");
                    out.println("<td>" + p.getId() + "</td>");
                    out.println("<td>" + p.getName() + "</td>");
                    out.println("<td>" + p.getRole() + "</td>");
                    out.println("<td>" + p.getMatches() + "</td>");
                    out.println("<td>" + p.getRuns() + "</td>");
                    out.println("<td>" + p.getWickets() + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            }
            out.println("</center></body></html>");
        }

        // ✅ SHOW UPDATE FORM (FIXED)
        else if (uri.endsWith("editform.do")) {

            int id = Integer.parseInt(req.getParameter("id"));
            CricketPlayer p = service.getPlayerById(id);

            if (p == null) {
                req.getRequestDispatcher("notexisted.html").forward(req, res);
                return;
            }

            out.println("<html><body style='background:#0b1c2d;color:white;font-family:Arial'>");
            out.println("<center><h2 style='color:#1e90ff'>✏ Update Player</h2>");

            out.println("<form method='post' action='update.do'>");
            out.println("<input type='hidden' name='id' value='" + p.getId() + "'>");

            out.println("Name: <input name='name' value='" + p.getName() + "'><br><br>");
            out.println("Role: <input name='role' value='" + p.getRole() + "'><br><br>");
            out.println("Matches: <input name='matches' value='" + p.getMatches() + "'><br><br>");
            out.println("Runs: <input name='runs' value='" + p.getRuns() + "'><br><br>");
            out.println("Wickets: <input name='wickets' value='" + p.getWickets() + "'><br><br>");

            out.println("<button>Update Player</button>");
            out.println("</form>");

            out.println("</center></body></html>");
        }
    }

    // ================= POST =================
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        // ✅ ADD PLAYER
        if (uri.endsWith("add.do")) {

            CricketPlayer p = new CricketPlayer(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("name"),
                req.getParameter("role"),
                Integer.parseInt(req.getParameter("matches")),
                Integer.parseInt(req.getParameter("runs")),
                Integer.parseInt(req.getParameter("wickets"))
            );
            redirect(service.addPlayer(p), req, res);
        }

        // ✅ SEARCH PLAYER
        else if (uri.endsWith("search.do")) {

            int id = Integer.parseInt(req.getParameter("id"));
            CricketPlayer p = service.getPlayerById(id);

            if (p == null) {
                req.getRequestDispatcher("notexisted.html").forward(req, res);
            } else {
                PrintWriter out = res.getWriter();
                out.println("<html><body style='background:#0b1c2d;color:white'>");
                out.println("<center><h2>🏏 Player Found</h2>");
                out.println("<p>Name: " + p.getName() + "</p>");
                out.println("<p>Role: " + p.getRole() + "</p>");
                out.println("<p>Matches: " + p.getMatches() + "</p>");
                out.println("<p>Runs: " + p.getRuns() + "</p>");
                out.println("<p>Wickets: " + p.getWickets() + "</p>");
                out.println("</center></body></html>");
            }
        }

        // ✅ DELETE PLAYER
        else if (uri.endsWith("delete.do")) {

            int id = Integer.parseInt(req.getParameter("id"));
            redirect(service.deletePlayer(id), req, res);
        }

        // ✅ UPDATE PLAYER (WORKING)
        else if (uri.endsWith("update.do")) {

            CricketPlayer p = new CricketPlayer(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("name"),
                req.getParameter("role"),
                Integer.parseInt(req.getParameter("matches")),
                Integer.parseInt(req.getParameter("runs")),
                Integer.parseInt(req.getParameter("wickets"))
            );
            redirect(service.updatePlayer(p), req, res);
        }
    }

    private void redirect(String status, HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        if ("success".equals(status))
            req.getRequestDispatcher("success.html").forward(req, res);
        else if ("existed".equals(status))
            req.getRequestDispatcher("existed.html").forward(req, res);
        else
            req.getRequestDispatcher("failure.html").forward(req, res);
    }
}
