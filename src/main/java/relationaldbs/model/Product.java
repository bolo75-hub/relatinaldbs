package relationaldbs.model;

public class Product {

	// fields
	private long id;

	private String name;

	private String description;

	private String category;

	private String subCategory;

	private double price;

	private String brand;
	
	private int stock;
	

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Product(long id, String name, String description, String category, String subCategory, double price,
			String brand, int stock) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.category = category;
		this.subCategory = subCategory;
		this.price = price;
		this.brand = brand;
		this.stock = stock;
	}

	
	
}
