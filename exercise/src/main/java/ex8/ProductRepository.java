package ex8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {

	Map<String, Product> products = new HashMap<>();

	public ProductRepository() {
	Product book1 = new Product("B1111", "데이터베이스", 30000, "데이터베이스 이론, SQL, 정규화, E-R 다이아그램", "생생출판사", "DB", 100, "신상도서" );
	products.put("B1111", book1);
	Product book2 = new Product("B2222", "DB와 JSP", 25000, "데이터베이스, JSP, HTML, Servlet,JDBC", "한물출판사", "Web", 2000, "중고도서");
	products.put("B2222", book2);
	Product book3 = new Product("B3333", "Spring", 40000, "Spring Framwork, Spring Boot, Java Bean", "생생출판사", "Web", 500, "재생도서");
	products.put("B3333", book3);
	}

	public List<Product> findAll() {
		return new ArrayList<>(products.values());
	}

	public Product find(String id) {
		return products.get(id);
	}

	public void addProduct(String id, Product product) {
		products.put(id, product);
	}
}