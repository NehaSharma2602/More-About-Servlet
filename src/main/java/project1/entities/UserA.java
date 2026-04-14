package project1.entities;

public class UserA {

	private Integer id;
	
	private String name;
	
	private String email;
	
	private String password;
	
	private Long phone;
	
	private String username;

	public UserA(Integer id, String name, String email, String password, Long phone, String username) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.username = username;
	}

	public UserA(String name, String email, String password, Long phone, String username) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.username = username;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
}
