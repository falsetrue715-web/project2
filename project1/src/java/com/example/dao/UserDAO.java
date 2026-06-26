package com.example.dao;

import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.Query;
import java.util.List;

public class UserDAO {

    // Method to save a User
    public boolean saveUser(User user) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            session.save(user);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    // Method to update a User
    public void updateUser(User user) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            session.update(user);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    }

    // Method to delete a User
    public void deleteUser(Integer userId) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            User user = (User) session.get(User.class, userId);
            if (user != null) {
                session.delete(user);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    }

    // Method to get a User by ID
    public User getUserById(Integer userId) {
        User user = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            user = (User) session.get(User.class, userId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
            
        return user;
    }
    
    public User getUserByUsername(String username) {
        User user = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            Query qu = session.createQuery("FROM User u WHERE u.username = :username");
            qu.setParameter("username", username);
            user = (User) qu.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
        
        return user;
    }

    // Method to get all Users
    @SuppressWarnings("unchecked")
    public List<User> getAllUsers() {
        List<User> users = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query query = session.createQuery("FROM User");
            users = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        session.close();
        return users;
    }
}
