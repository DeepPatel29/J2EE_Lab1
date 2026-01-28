package com.example.jmstutorial;

import java.io.*;
import jakarta.annotation.Resource;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/send")
public class HelloServlet extends HttpServlet {

    @Resource(lookup = "java:/jms/queue/TestQueue")
    private Queue queue;

    @Resource(lookup = "java:/ConnectionFactory")
    private ConnectionFactory connectionFactory;

    // Use doPost to handle the form submission
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Retrieve the dynamic message from the form input
        String userMsg = req.getParameter("userMessage");

        try (JMSContext context = connectionFactory.createContext()) {
            // Send the user's message instead of a hardcoded string
            context.createProducer().send(queue, userMsg);

            // Display a confirmation label on a new response page [cite: 293]
            resp.setContentType("text/html");
            PrintWriter out = resp.getWriter();
            out.println("<html><body>");
            out.println("<h2>Status: Message Sent Successfully!</h2>");
            out.println("<p><strong>Payload:</strong> " + userMsg + "</p>");
            out.println("<a href='index.jsp'>Send another message</a>");
            out.println("</body></html>");
        }
    }
}