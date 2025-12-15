package es.upm.aled.contador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Servlet implementation class ServletContador
 */
@WebServlet("/contador")
public class ServletContador extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletContador() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	InputStream file = getServletContext().getResourceAsStream("contador.html");
	InputStreamReader reader1 = new InputStreamReader(file);
	BufferedReader html = new BufferedReader(reader1);
	String pagina = "";
	String linea;
	while((linea = html.readLine()) != null) {
		pagina += linea;
	}
	
	HttpSession sesion = request.getSession();
	Integer n = (Integer) sesion.getAttribute("contador");
	if(n==null) {
		n=1;
	} else {
		n++;
	}
	sesion.setAttribute("contador", n);
	
	pagina = pagina.replace("<h2>Visita número X</h2>", "<h2>Visita número " + n + " </h2>");
	PrintWriter out = response.getWriter();
	response.setContentType("text/html");
	out.println(pagina);
	out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("contador.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		String pagina = "";
		String linea;
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		HttpSession sesion = request.getSession();
		sesion.setAttribute("contador", 0);
		
		String urlPaginaContador = request.getContextPath() + "/contador";
		response.sendRedirect(urlPaginaContador);
	}

}
