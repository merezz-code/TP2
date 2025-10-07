

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/MyServletTwo")
public class MyServletTwo extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public MyServletTwo() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer le paramètre "nom" passé dans l’URL
        String nom = request.getParameter("nom");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body style='font-family:Arial;text-align:center;'>");
        out.println("<h2>Bienvenue sur ma deuxième Servlet 🎉</h2>");
        if (nom != null && !nom.isEmpty()) {
            out.println("<p>Bonjour <b>" + nom + "</b> ! Ravi de te voir ici 😊</p>");
        } else {
            out.println("<p>Bonjour invité 👋 ! Ajoute ?nom=TonNom dans l’URL pour personnaliser l’accueil.</p>");
        }
        out.println("</body></html>");
    }
}
