package com.itwill.user;

import java.util.List;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.itwill.user.mapper.UserMapper;

@Repository
public class UserDaoImpl implements UserDao {
	@Autowired
	private UserMapper userMapper;
	
	@Override
	public int update(User user) throws Exception {
		System.out.println("#### UserDaoImp : update() 호출  ");
		return userMapper.update(user);
	}

	@Override
	public User findUser(String userId) throws Exception {
		System.out.println("#### UserDaoImp : findUser() 호출  ");
		return userMapper.findUser(userId);
	}

	@Override
	public List<User> findUserList() throws Exception {
		System.out.println("#### UserDaoImp : findUserList 호출  ");
		return userMapper.findUserList();
	}

	@Override
	public int insert(User user) throws Exception {
		System.out.println("#### UserDaoImp : insert() 호출  ");
		return userMapper.insert(user);
	}

	@Override
	public int delete(String userId) throws Exception {
		System.out.println("#### UserDaoImp : delete() 호출  ");
		return userMapper.delete(userId);
	}

	@Override
	public int countByUserId(String userId) throws Exception {
		System.out.println("#### UserDaoImp : countByUserId 호출  ");
		return userMapper.countByUserId(userId);
	}

}