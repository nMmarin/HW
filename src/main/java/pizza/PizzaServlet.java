package pizza;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/pizza")
public class PizzaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String pizza = req.getParameter("pizza");
        String[] toppings = req.getParameterValues("topping");
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String email = req.getParameter("email");
        String address = req.getParameter("address");

        out.println("<html><body>");
        out.println("<h1>✅ Заказ принят</h1>");

        out.println("<p><b>Пицца:</b> " + pizza + "</p>");

        out.println("<p><b>Топпинги:</b>");
        if (toppings != null) {
            for (String t : toppings) {
                out.println(" " + t);
            }
        } else {
            out.println(" без топпингов");
        }
        out.println("</p>");

        out.println("<p><b>Имя:</b> " + name + "</p>");
        out.println("<p><b>Телефон:</b> " + phone + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Адрес:</b> " + address + "</p>");

        out.println("<hr>");
        out.println("<a href='pizza.jsp'>Новый заказ</a>");

        out.println("</body></html>");
    }
}
