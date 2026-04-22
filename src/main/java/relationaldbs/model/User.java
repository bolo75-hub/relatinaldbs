package relationaldbs.model;

import java.time.LocalDate;

public class User {

	//fields
	private long id;

	private String name;

	private String password;
	//The money that the user has in his account
	private double balance;

	private boolean isVIP;

    private String email;

    private int age;

    private String countryCode;

    private String status;

	
	//methods
	
	
	public boolean isVIP() {
		return isVIP;
	}

	public void setVIP(boolean isVIP) {
		this.isVIP = isVIP;
	}

	public String getPassword() {
		return password;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    //constructors


    public User(long id, String name, String password, double balance, boolean isVIP
            , String email, int age, String countryCode, String status) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.balance = balance;
        this.isVIP = isVIP;
        this.email = email;
        this.age = age;
        this.countryCode = countryCode;
        this.status = status;
    }
}
