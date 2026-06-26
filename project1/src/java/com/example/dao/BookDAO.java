package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import com.example.model.Book;
import com.example.util.HibernateUtil;
import org.hibernate.Query; 

public class BookDAO {

    // Save a Book entity to the database
    public void saveBook(Book book) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            session.save(book);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        } 
        
        session.close();
    }

    // Update an existing Book entity in the database
    public void updateBook(Book book) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            session.update(book);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
    } 

    // Delete a book by id
    public void deleteBook(int idBooks) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            Book bookToDelete = (Book) session.get(Book.class, idBooks);

            if (bookToDelete != null) {
                session.delete(bookToDelete);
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

    // Get a single Book by id
    public Book getBookById(int idBooks) {
        Transaction transaction = null;
        Book book = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            book = (Book) session.get(Book.class, idBooks);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        session.close();
        return book;
    }

    // Get a list of all books
    @SuppressWarnings("unchecked")
    public List<Book> getAllBooks() {
        Transaction transaction = null;
        List<Book> listOfBooks = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            Query query = session.createQuery("from Book");  // Tidak ada generik
            listOfBooks = (List<Book>) query.list();  // Cast manual ke List<Book>
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            
            e.printStackTrace();
        } 
        session.close();
        return listOfBooks;
    }

    // Get books by title
    @SuppressWarnings("unchecked")
    public List<Book> getBooksByTitle(String title) {
        Transaction transaction = null;
        List<Book> books = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            Query query = session.createQuery("from Book where title = :title");  // Tidak ada generik
            query.setParameter("title", title);
            books = (List<Book>) query.list();  // Cast manual ke List<Book>
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } 
        
        session.close();
        return books;
    }

    @SuppressWarnings("unchecked")
    public List<Book> getBooksByGenre(String genre) {
        List<Book> books = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query query = session.createQuery("FROM Book b WHERE b.genre.nameGenre = :genre");  // Tidak ada generik
            query.setParameter("genre", genre);
            books = (List<Book>) query.list();  // Cast manual ke List<Book>
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        session.close();
        return books;
    }
}
