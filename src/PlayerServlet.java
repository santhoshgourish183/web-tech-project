import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// The @WebServlet annotation links the form action to this specific file
@WebServlet("/PlayerServlet")
public class PlayerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String SESSION_NAME = "registration.playerName";
    private static final String SESSION_NATIONALITY = "registration.nationality";
    private static final String SESSION_COUNTRY = "registration.countryName";
    private static final String SESSION_POSITION = "registration.position";
    private static final String SESSION_PRICE = "registration.basePrice";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(SESSION_NAME) == null) {
            response.sendRedirect(request.getContextPath() + "/blah%20(original).html");
            return;
        }

        String name = (String) session.getAttribute(SESSION_NAME);
        String nationality = (String) session.getAttribute(SESSION_NATIONALITY);
        String country = (String) session.getAttribute(SESSION_COUNTRY);
        String position = (String) session.getAttribute(SESSION_POSITION);
        String price = (String) session.getAttribute(SESSION_PRICE);
        session.removeAttribute(SESSION_NAME);
        session.removeAttribute(SESSION_NATIONALITY);
        session.removeAttribute(SESSION_COUNTRY);
        session.removeAttribute(SESSION_POSITION);
        session.removeAttribute(SESSION_PRICE);

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Registration Complete</title></head>");
        out.println("<body style='font-family: Segoe UI, sans-serif; background-color: #0f2c59; margin: 0; padding: 32px; min-height: 100vh; display: flex; align-items: center; justify-content: center; color: #333;'>");
        out.println("<main style='background-color: #f5f8ff; width: 90%; max-width: 500px; padding: 35px; border-radius: 12px; box-shadow: 0 15px 35px rgba(0,0,0,0.4); text-align: center;'>");
        out.println("<h2 style='color: #0c2340; margin-top: 0;'>Player Registration Complete</h2>");
        out.println("<p role='status'>Registration details were carried to this page using your session.</p>");
        out.println("<div style='text-align: left; background: white; padding: 20px; border-radius: 6px; border: 1px solid #b0c4de;'>");
        out.println("<p><strong>Player Name:</strong> " + escapeHtml(name) + "</p>");
        out.println("<p><strong>Nationality:</strong> " + escapeHtml(nationality) + " (" + escapeHtml(country) + ")</p>");
        out.println("<p><strong>Playing Position:</strong> " + escapeHtml(position) + "</p>");
        out.println("<p><strong>Base Price Enrolled:</strong> &#8377; " + escapeHtml(price) + " Lakhs</p>");
        out.println("</div><p><a href='" + request.getContextPath() + "/blah%20(original).html'>Register another player</a></p>");
        out.println("<p><a href='" + request.getContextPath() + "/registered-players.html'>View registered players</a></p>");
        out.println("<a href='" + request.getContextPath() + "/dashboard.html'>Proceed to Dashboard View</a>");
        out.println("</main></body></html>");
    }

    // doPost processes the HTTP POST request triggered by your form submission
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String name = valueOrEmpty(request.getParameter("playerName"));
        String nationality = valueOrEmpty(request.getParameter("nationality"));
        String country = valueOrEmpty(request.getParameter("countryName"));
        String position = valueOrEmpty(request.getParameter("position"));
        String priceText = valueOrEmpty(request.getParameter("basePrice"));

        if (name.isBlank() || name.length() > 100 || country.isBlank() || country.length() > 80
                || !("Indian".equals(nationality) || "Overseas".equals(nationality))
                || !("Batsman".equals(position) || "Bowler".equals(position)
                || "All-Rounder".equals(position) || "Wicketkeeper".equals(position))) {
            sendValidationError(response, "Enter a player name and country, then choose valid registration options.");
            return;
        }

        BigDecimal price;
        try {
            if (priceText.isBlank() || priceText.length() > 32) {
                throw new NumberFormatException();
            }
            price = new BigDecimal(priceText);
        } catch (NumberFormatException exception) {
            sendValidationError(response, "Enter a valid base price of at least 20 Lakhs.");
            return;
        }

        if (price.compareTo(BigDecimal.valueOf(20)) < 0) {
            sendValidationError(response, "The minimum base price is 20 Lakhs.");
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute(SESSION_NAME, name);
        session.setAttribute(SESSION_NATIONALITY, nationality);
        session.setAttribute(SESSION_COUNTRY, country);
        session.setAttribute(SESSION_POSITION, position);
        session.setAttribute(SESSION_PRICE, price.toString());
        response.sendRedirect(request.getContextPath() + "/PlayerServlet");
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value.trim();
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private void sendValidationError(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Check Registration</title></head>");
        out.println("<body style='font-family: Segoe UI, sans-serif; padding: 32px;'>");
        out.println("<h1>Registration needs attention</h1><p>" + escapeHtml(message) + "</p>");
        out.println("<p><a href='blah%20(original).html'>Return to the registration form</a></p>");
        out.println("</body></html>");
    }
}
