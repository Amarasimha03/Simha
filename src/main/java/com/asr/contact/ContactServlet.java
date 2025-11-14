package com.asr.contact;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/contact")
public class ContactServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String subject = req.getParameter("subject");
        String message = req.getParameter("message");

        boolean saved = ContactDAO.saveMessage(name, email, subject, message);
        boolean mailed = MailSender.sendMail(name, email, subject, message);

        if (saved && mailed) {
            req.setAttribute("success", "Message sent successfully!");
        } else {
            req.setAttribute("error", "Failed to send your message.");
        }

        req.getRequestDispatcher("Contact.html").forward(req, resp);
    }
}
