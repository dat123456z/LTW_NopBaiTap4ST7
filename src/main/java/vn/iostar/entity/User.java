package vn.iostar.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userid;
	 @Column(name = "username", columnDefinition = "NVARCHAR(255)")
	private String username;
	 @Column(name = "password", columnDefinition = "NVARCHAR(255)")
	private String password;
	 @Column(name = "role", length = 50)	
	private int roleid; //1 admin 2 là user
	  @Column(name = "email", columnDefinition = "NVARCHAR(255)")
	private String email;
	
	  @OneToMany(
			    mappedBy = "user",
			    cascade = CascadeType.ALL,
			    orphanRemoval = true,
			    fetch = FetchType.LAZY
			)
			private List<Category> categories = new ArrayList<>();

	public User(int userid, String username, String password, int role, String email, List<Category> categories) {
		super();
		this.userid = userid;
		this.username = username;
		this.password = password;
		this.roleid = role;
		this.email = email;
		this.categories = categories;
	}

	public User() {
		super();
	}

	public long getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}





	public int getRoleid() {
		return roleid;
	}

	public void setRoleid(int roleid) {
		this.roleid = roleid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	  
}
