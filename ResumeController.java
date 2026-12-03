/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.csc584.controller;



import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpSession;

import com.csc584.model.ResumeBean;

public class ResumeController extends HttpServlet {
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ResumeController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ResumeController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        
   
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        

    response.setContentType("text/html;charset=UTF-8");
    PrintWriter out = response.getWriter();

    //2026137539
    int L1 = 9;
    int L2 = 3;

    // get data from form
    String name = request.getParameter("stdName");
    String id = request.getParameter("stdId");
    String email = request.getParameter("stdEmail");
    String programCode = request.getParameter("stdProgramCode");
    double cgpa = Double.parseDouble(request.getParameter("stdCgpa"));
    String objectives = request.getParameter("stdCareerObjectives");
    double yearOfExperience = Double.parseDouble(request.getParameter("stdYearOfExperience"));
    String[] skills = request.getParameterValues("stdSkills");
    String internship = request.getParameter("stdInternship");
    boolean internshipStd = "Yes".equals(internship);
    int token = Integer.parseInt(request.getParameter("securityToken_539"));

    // 1. errors
    if (!email.contains("@student.uitm.edu.my")) {
        out.println("<h3>Error: Email must contain @student.uitm.edu.my</h3>");
        return;
    }
    if (cgpa < 0.00 || cgpa > 4.00) {
        out.println("<h3>Error: CGPA must be between 0.00 and 4.00</h3>");
        return;
    }
    if (token != (L1 + L2)) {
        out.println("<h3>Error: Invalid security token</h3>");
        return;
    }

    // 2. session + edit counter
    HttpSession session = request.getSession();
    Integer count = (Integer) session.getAttribute("editCount");
    if (count == null) {
        count = 0;
    } else {
        count = count + 1;
    }
    session.setAttribute("editCount", count);

    if (count > (L1 + 5)) {
        out.println("<h3>You have reached your edit limit for this session!</h3>");
        return;
    }

    // create resume object
    ResumeBean resumeBean = new ResumeBean(name, id, email, programCode, objectives,
            cgpa, yearOfExperience, skills, internshipStd);

    double score = resumeBean.calculateStrength_7539();

    session.setAttribute("candidate_2026137539_profile", resumeBean);

    // 3. preview
    String css = request.getContextPath() + "/style_1.css";

    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head>");
    out.println("<meta charset=\"UTF-8\">");
    out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
    out.println("<title>Resume Preview</title>");
    out.println("<link rel=\"stylesheet\" href=\"" + css + "\">");
    out.println("</head>");
    out.println("<body>");
    out.println("<div class=\"preview\">");
    out.println("<h2 class=\"preview-title\">Resume Preview</h2>");
    out.println("<p class=\"preview-row\">Name: " + name + "</p>");
    out.println("<p class=\"preview-row\">ID: " + id + "</p>");
    out.println("<p class=\"preview-row\">Email: " + email + "</p>");
    out.println("<p class=\"preview-row\">Program Code: " + programCode + "</p>");
    out.println("<p class=\"preview-row\">CGPA: " + cgpa + "</p>");
    out.println("<p class=\"preview-row\">Career Objectives: " + objectives + "</p>");
    out.println("<p class=\"preview-row\">Years of Experience: " + yearOfExperience + "</p>");

    out.println("<p class=\"preview-row\">Skills: ");
    if (skills != null) {
        for (int i = 0; i < skills.length; i++) {
            out.println(skills[i] + " ");
        }
    } else {
        out.println("None");
    }
    out.println("</p>");

    out.println("<p class=\"preview-row\">Ready for Internship: " + (internshipStd ? "Yes" : "No") + "</p>");
    out.println("<h3 class=\"preview-score\">Profile Strength Score: " + score + " %</h3>");
    out.println("<p class=\"preview-count\">Edit count: " + count + "/14</p>");
    out.println("</div>");
    out.println("</body></html>");
    }
    
   
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
