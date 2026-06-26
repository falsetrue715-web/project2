package com.example.dao;

/**
 *
 * @author DHIYAA MALAAA
 */
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Optional;
import com.example.model.Genre;
import com.example.util.HibernateUtil;

public class GenreDAO {

    // Save a new Genre entity to the database
    public void saveGenre(Genre genre) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            session.save(genre);  // Save genre object
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Update an existing Genre entity
    public void updateGenre(Genre genre) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try  {
            transaction = session.beginTransaction();
            session.update(genre);  // Update genre object
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Retrieve a Genre by its ID
    public Genre getGenreById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Genre genre = null;
        try {
            genre = (Genre) session.get(Genre.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return genre;
    }

    // Retrieve all genres from the database
    @SuppressWarnings("unchecked")
    public List<Genre> getAllGenres() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Genre").list();  // Fetch all genres
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Delete a Genre by its ID
    public void deleteGenreById(int id) {
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            transaction = session.beginTransaction();
            Genre genre = (Genre) session.get(Genre.class, id);  // Fetch genre by ID
            if (genre != null) {
                session.delete(genre);  // Delete genre
                transaction.commit();
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}

