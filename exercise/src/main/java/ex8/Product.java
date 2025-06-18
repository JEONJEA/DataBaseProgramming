package ex8;



public class Product {

	private String productId;		//도서 아이디
	private String pname;			//도서명
	private Integer unitPrice;	 	//도서 가격
	private String description; 	//도서 설명
	private String manufacturer;	//출판사
	private String category; 		//분류
	private long unitsInStock; 		//재고수 
	private String condition; 		//신상도서 or 중고도서 or 재생도서

	public Product(String productId, String pname, Integer unitPrice, String description, String
			manufacturer, String category, long unitsInStock, String condition) {
			this.productId = productId;
			this.pname = pname;
			this.unitPrice = unitPrice;
			this.description = description;
			this.manufacturer = manufacturer;
			this.category = category;
			this.unitsInStock = unitsInStock;
			this.condition = condition;
			}


	public String getProductId() {
		return productId;
	}
	
	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public Integer getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Integer unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public long getUnitsInStock() {
		return unitsInStock;
	}

	public void setUnitsInStock(long unitsInStock) {
		this.unitsInStock = unitsInStock;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}
}
