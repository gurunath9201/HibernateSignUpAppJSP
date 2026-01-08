package com.fullstack.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	
	private String userName;
	
	private long userContactNo;
	
	private String userAddress;
	
	private String userEmailId;
	
	private String userPassword;
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(String userName, long userContactNo, String userAddress, String userEmailId, String userPassword) {
		super();
		this.userName = userName;
		this.userContactNo = userContactNo;
		this.userAddress = userAddress;
		this.userEmailId = userEmailId;
		this.userPassword = userPassword;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public long getUserContactNo() {
		return userContactNo;
	}

	public void setUserContactNo(long userContactNo) {
		this.userContactNo = userContactNo;
	}

	public String getUserAddress() {
		return userAddress;
	}

	public void setUserAddress(String userAddress) {
		this.userAddress = userAddress;
	}

	public String getUserEmailId() {
		return userEmailId;
	}

	public void setUserEmailId(String userEmailId) {
		this.userEmailId = userEmailId;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", userContactNo=" + userContactNo
				+ ", userAddress=" + userAddress + ", userEmailId=" + userEmailId + ", userPassword=" + userPassword
				+ "]";
	}
	
	
}
