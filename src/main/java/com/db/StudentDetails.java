package com.db;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentDetails")
public class StudentDetails extends HttpServlet {

    // ✅ Declare map at class level
    Map<Integer, Student> stdmap = new HashMap<>();

    // POST → Add Student
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String branch = request.getParameter("branch");

        Student std = new Student(id, name, email, branch);
        stdmap.put(id, std);

        out.println("<h3>Data added successfully</h3>");
    }

    // GET → Fetch Student
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));
        Student std = stdmap.get(id);

        if (std != null) {
            out.println("<h3>Student Details</h3>");
            out.println("ID: " + std.getId() + "<br>");
            out.println("Name: " + std.getName() + "<br>");
            out.println("Email: " + std.getEmail() + "<br>");
            out.println("Branch: " + std.getBranch());
        } else {
            out.println("<h3>No Student Found</h3>");
        }
    }
}
