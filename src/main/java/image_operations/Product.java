package image_operations;

public class Product {
	
	private Integer id;
	
	private String name;
	
	private double price;
	
	private double rating;
	
	private byte[] image;
	
	public Product(Integer id, String name, double price, double rating, byte[] image) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.rating = rating;
		this.image = image;
	}

	public Product(String name, double price, double rating, byte[] image) {
		super();
		this.name = name;
		this.price = price;
		this.rating = rating;
		this.image = image;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}
	





	
	

}
