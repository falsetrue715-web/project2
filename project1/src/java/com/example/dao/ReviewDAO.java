package com.example.dao;

import com.example.model.Review;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.Query;
import com.example.util.HibernateUtil;
import java.util.List;

public class ReviewDAO {

    public void saveReview(Review review) {
        Transaction transaction = null;
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(review);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    }

    public Review getReviewById(int reviewId) {
        Session session = null;
        Review review = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            Query qu = session.createQuery("from Review r WHERE r.idReview = :reviewId").setParameter("reviewId", reviewId);
            review = (Review) qu.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
        return review;
    }

    @SuppressWarnings("unchecked")
    public List<Review> getReviews(int bookId) {
        Session session = null;
        List<Review> reviews = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            reviews = session.createQuery("from Review r WHERE r.book.idBooks = :bookId").setParameter("bookId", bookId).list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
        return reviews;
    }

    public void updateReview(Review review) {
        Transaction transaction = null;
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(review);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    }
   // Delete review by ID method
    public void deleteReviewById(int reviewId) {
        Transaction transaction = null;
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            // Fetch the review object to be deleted
            Review review = (Review) session.get(Review.class, reviewId);
            if (review != null) {
                // Delete the review if it exists
                session.delete(review);
                transaction.commit();
            } else {
                System.out.println("Review not found with ID: " + reviewId);
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } 
        
        session.close();
    }


    public void addReview(Review newReview) {
        Transaction transaction = null;
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(newReview);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    }

    @SuppressWarnings("unchecked")
    public List<Review> getAllReviews() {
        Session session = null;
        List<Review> reviews = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            reviews = session.createQuery("from Review").list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
        return reviews;
    }

}
