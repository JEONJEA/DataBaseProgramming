package ex9;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.BeanUtils;

@WebServlet("/bm2control")
public class BookMarket2Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	BookDAO dao;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		dao = new BookDAO();
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String action = request.getParameter("action");
		String view = "";
		
		if(action == null) {
			getServletContext().getRequestDispatcher("/bm2control?action=welcome").forward(request, response);
		} else {
			switch(action) {
				case "welcome": view = welcome(request, response);break;
				case "login": view = login(request, response);break;
				case "welcomeUser": view = welcomeUser(request, response);break;
				case "productInfoList": view = productInfoList(request, response);break;
				case "productInfo": view = productInfo(request, response);break;
				case "addProduct": view = addProduct(request, response);break;
				case "processLogin": view = processLogin(request, response);break;
				case "processLogout": view = processLogout(request, response);break;
				case "processAddProduct": view = processAddProduct(request, response);break;
			}
			getServletContext().getRequestDispatcher("/ex10/"+view).forward(request, response);		
		}
	}
	
	private String welcome(HttpServletRequest request, HttpServletResponse response) {
		return "welcome.jsp";
	}
	
	private String login(HttpServletRequest request, HttpServletResponse response) {
		return "login.jsp";
	}

	private String welcomeUser(HttpServletRequest request, HttpServletResponse response) {
		return "welcomeUser.jsp";
	}

	private String productInfoList(HttpServletRequest request, HttpServletResponse response) {
		request.setAttribute("books", dao.findAll());
		return "productInfoList.jsp";
	}

	private String productInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		request.setAttribute("b", dao.find(request.getParameter("id")));
		return "productInfo.jsp";
	}
	
	private String addProduct(HttpServletRequest request, HttpServletResponse response) {
		return "addProduct.jsp";
	}
		
	private String processLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		String id = request.getParameter("id");
		String password = request.getParameter("password");

		HttpSession session = request.getSession();
		session.setAttribute("sessionId", id);

		return "welcomeUser.jsp";		
	}

	private String processLogout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		session.invalidate();

		return "welcome.jsp";		
	}

	public String processAddProduct(HttpServletRequest request, HttpServletResponse response) {
		Book b = new Book();
		try {
			BeanUtils.populate(b, request.getParameterMap());
		} catch (Exception e) {
			e.printStackTrace();
		}
		dao.insert(b);
		return productInfoList(request, response);
	}
}