package ex8;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/bmcontrol")
public class BookMarketController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	ProductRepository repository;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		repository = new ProductRepository();
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String action = request.getParameter("action");
		String view = "";
		if (action == null) {
			getServletContext().getRequestDispatcher("/bmcontrol?action=welcome").forward(request, response);
		} else {
			switch (action) {
			case "welcome":
				view = welcome(request, response);
				break;
			case "login":
				view = login(request, response);
				break;
			case "welcomeUser":
				view = welcomeUser(request, response);
				break;
			case "productInfoList":
				view = productInfoList(request, response);
				break;
			case "productInfo":
				view = productInfo(request, response);
				break;
			case "addProduct":
				view = addProduct(request, response);
				break;
			case "processLogin":
				view = processLogin(request, response);
				break;
			case "processLogout":
				view = processLogout(request, response);
				break;
			case "processAddProduct":
				view = processAddProduct(request, response);
				break;
			}
			getServletContext().getRequestDispatcher("/ex9/" + view).forward(request, response);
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
		request.setAttribute("products", repository.findAll());
		return "productInfoList.jsp";
	}

	private String productInfo(HttpServletRequest request, HttpServletResponse response)
	        throws UnsupportedEncodingException {
	    request.setCharacterEncoding("UTF-8");
	    request.setAttribute("p", repository.find(request.getParameter("id")));
	    return "productInfo.jsp";
	}


	private String addProduct(HttpServletRequest request, HttpServletResponse response) {
		return "addProduct.jsp";
	}

	private String processLogin(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		HttpSession session = request.getSession();
		session.setAttribute("sessionId", id);
		return "welcomeUser.jsp";
	}

	private String processLogout(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		session.invalidate();
		return "welcome.jsp";
	}

	private String processAddProduct(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String productId = request.getParameter("productId");
		String name = request.getParameter("name");
		String unitPrice = request.getParameter("unitPrice");
		String description = request.getParameter("description");
		String manufacturer = request.getParameter("manufacturer");
		String category = request.getParameter("category");
		String unitsInStock = request.getParameter("unitsInStock");
		String condition = request.getParameter("condition");
		Integer price;
		if (unitPrice.isEmpty())
			price = 0;
		else
			price = Integer.valueOf(unitPrice);
		long stock;
		if (unitsInStock.isEmpty())
			stock = 0;
		else
			stock = Long.valueOf(unitsInStock);
		Product newProduct = new Product(productId, name, price, description, manufacturer, category, stock, condition);
		repository.addProduct(productId, newProduct);
		return productInfoList(request, response);
	}
}