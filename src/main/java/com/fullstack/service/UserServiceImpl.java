package com.fullstack.service;

import com.fullstack.dao.IUserDao;
import com.fullstack.dao.UserDaoImpl;
import com.fullstack.entity.User;

public class UserServiceImpl implements IUserService{

	IUserDao userDao=new UserDaoImpl();
	
	@Override
	public void userSignUp(User user) {
		// TODO Auto-generated method stub
		userDao.userSignUp(user);
	}

}
