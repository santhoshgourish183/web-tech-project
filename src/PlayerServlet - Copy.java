import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// The @WebServlet annotation links the form action to this specific file
@WebServlet("/PlayerServlet")
public class PlayerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // doPost processes the HTTP POST request triggered by your form submission
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Extract the text strings out of your HTML form inputs by their name attributes
        String name = request.getParameter("playerName");
        String nationality = request.getParameter("nationality");
        String country = request.getParameter("countryName");
        String position = request.getParameter("position");
        String price = request.getParameter("basePrice");

        // 2. Configure the server's output response type to render as HTML text
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 3. Generate the Dynamic Response Page based directly on what the user typed
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registration Processing</title>");
        out.println("</head>");
        out.println("<body style='font-family: \"Segoe UI\", sans-serif; background-color: #0f2c59; margin: 0; padding: 0; min-height: 100vh; display: flex; align-items: center; justify-content: center; color: #333;'>");
        
        // Opaque card layout matching your frontend design styling
        out.println("<div style='background-color: #f5f8ff; width: 90%; max-width: 500px; padding: 35px; border-radius: 12px; box-shadow: 0 15px 35px rgba(0,0,0,0.4); text-align: center;'>");
        out.println("<h2 style='color: #0c2340; margin-top: 0;'>Servlet Data Processed</h2>");
        out.println("<hr style='border: 1px solid #ef6c00; margin-bottom: 25px;'>");
        
        // Dynamically printing the exact parameters fetched from the network stream
        out.println("<div style='text-align: left; background: white; padding: 20px; border-radius: 6px; border: 1px solid #b0c4de;'>");
        out.println("<p style='margin: 10px 0;'><strong>Player Name:</strong> " + name + "</p>");
        out.println("<p style='margin: 10px 0;'><strong>Nationality:</strong> " + nationality + " (" + country + ")</p>");
        out.println("<p style='margin: 10px 0;'><strong>Playing Position:</strong> " + position + "</p>");
        out.println("<p style='margin: 10px 0;'><strong>Base Price Enrolled:</strong> ₹ " + price + " Lakhs</p>");
        out.println("</div>");
        
        out.println("<br><br>");
        // Open the player overview dashboard after registration is complete.
        out.println("<a href='dashboard.html' style='display: inline-block; background-color: #0a2240; color: white; padding: 12px 25px; text-decoration: none; border-radius: 6px; font-weight: bold; text-transform: uppercase; font-size: 14px;'>Proceed to Dashboard View</a>");
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
