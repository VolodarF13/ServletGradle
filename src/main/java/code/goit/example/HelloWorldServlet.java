package code.goit.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(value = "/hello")
public class HelloWorldServlet extends HttpServlet {
    @Override
    public void init() throws ServletException{
        System.out.println("--- Servlet is starting! ---");
    }

    @Override
    public void destroy(){
        System.out.println("--- Servlet is dying! ---");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        int ageInt;
        String name = req.getParameter("user");
        String age = req.getParameter("age");

        String lessThan18 = "Тобі ще зарано пити каву ☕";
        String elderThan18 = "Ласкаво просимо до дорослого життя! \uD83D\uDCBC";

        try {
            if (age == null || age.isEmpty()) {
                age = "0";
            }
            ageInt = Integer.parseInt(age);
        } catch (NumberFormatException e) {
            System.err.println("Not correct age. Please try again." + e.getMessage());
            ageInt = 0;
        }

        if (name == null || name.isEmpty()) {
            name = "Stranger";
        }


        User user = new  User(name, ageInt);
        session.setAttribute("user", user);

        resp.setContentType("text/html; charset=UTF-8");
        resp.getWriter().write("<h1>Привіт, " + name + "! Вік: " + ageInt + " років. </h1>");

        if (ageInt < 18) {
            session.setAttribute("error", lessThan18);
            resp.getWriter().write(lessThan18);
            resp.sendRedirect("index.jsp");
            return;
        } else {
            resp.getWriter().write(elderThan18);
            resp.sendRedirect("welcome.jsp");
            resp.getWriter().write("<p> Сервлет працює через smartSukaTomcat!</p>");
            return;
        }

    }
}
