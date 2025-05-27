package ex8;

import java.util.ArrayList;

public class ProductRepository {
	private ArrayList<Product> listOfProducts = new ArrayList<Product>();
	
	public ProductRepository() {
		Product book1 = new Product("B1111", "데이터베이스", 30000);
		book1.setDescription("데이터베이스 이론, SQL, 정규화, E-R 다이어그램");
		book1.setCategory("DB");
		book1.setManufacturer("생생출판사");
		book1.setUnitsInStock(100);
		book1.setCondition("신상도서");
		
		Product book2 = new Product("B2222", "DB와 JSP", 25000);
		book2.setDescription("데이터베이스, JSP, HTML, Servlet, JDBC");
		book2.setCategory("Web");
		book2.setManufacturer("한물출판사");
		book2.setUnitsInStock(2000);
		book2.setCondition("중고도서");
		
		Product book3 = new Product("B3333", "Spring", 40000);
		book3.setDescription("Spring Framework, Spring Boot, Java Bean");
		book3.setCategory("Web");
		book3.setManufacturer("생생출판사");
		book3.setUnitsInStock(500);
		book3.setCondition("재생도서");
		
		listOfProducts.add(book1);
		listOfProducts.add(book2);
		listOfProducts.add(book3);
	}
	
	public ArrayList<Product> getAllProducts() {
		return listOfProducts;
	}
	
	public Product getProductById(String productId) {
		Product productById = null;
		
		for(int i = 0; i < listOfProducts.size(); i++) {
			Product product = listOfProducts.get(i);
			if(product != null && product.getProductId() != null && product.getProductId().equals(productId)) {
				productById = product;
				break;
			}
		}
		return productById;
	}
	
	public void addProduct(Product product) {
		listOfProducts.add(product);
	}
}
