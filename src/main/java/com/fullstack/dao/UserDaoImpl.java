package com.fullstack.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.fullstack.entity.User;
import com.fullstack.util.HibernateUtil;

public class UserDaoImpl implements IUserDao {

    @Override
    public void userSignUp(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.save(user);

            transaction.commit();
            System.out.println("User Data Inserted Successfully");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
