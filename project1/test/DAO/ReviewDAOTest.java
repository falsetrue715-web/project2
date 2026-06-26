package DAO; 

import com.example.dao.ReviewDAO;
import com.example.model.Book;
import com.example.model.Review;
import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.transaction.Transaction;
import java.util.ArrayList;
import java.util.List;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.*;
import org.mockito.runners.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ReviewDAOTest {
    @InjectMocks
    private ReviewDAO reviewDAO;
    
    @Mock
    private Session session;
    
    @Mock
    private Query query;
    
    @Mock
    private org.hibernate.Transaction transaction; // Ensure proper transaction type
    
    @BeforeClass
    public static void setUpClass() {
        System.out.println("******** Start Testing *********");    
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("******** End Testing **********");
    }
    
    @Before
    public void setUp() {
        reviewDAO = new ReviewDAO();
        session = mock(Session.class);
        query = mock(Query.class);
        transaction = mock(org.hibernate.Transaction.class); // Ensure using correct Transaction
        
        SessionFactory sessionFactory = mock(SessionFactory.class);
        when(sessionFactory.openSession()).thenReturn(session);
        
        HibernateUtil.setSessionFactory(sessionFactory); // Ensure the mocked factory is set
        when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
        
        when(session.beginTransaction()).thenReturn(transaction);
        when(query.list()).thenReturn(new ArrayList<Review>());
        when(session.createQuery(anyString())).thenReturn(query);    
    }

    @After
    public void tearDown() {
        System.out.println("\n");
    }

    @Test
public void testSaveReview() {
    // Create a Review object to be saved
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("This is a review comment.");
    review.setBook(new Book()); // Assuming you have a Book object to associate
    review.setUser(new User()); // Assuming you have a User object to associate

    // Setup mock for session and transaction
    when(session.beginTransaction()).thenReturn(transaction);
    when(session.getTransaction()).thenReturn(transaction);

    // Call the saveReview method
    reviewDAO.saveReview(review);

    // Verify that the save and commit methods were called
    verify(session).save(review);
    verify(transaction).commit();
    
    // Ensure the session is closed after the operation
    verify(session).close();
}

@Test
public void testSaveReviewException() {
    // Create a Review object to be saved
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("This is a review comment.");
    review.setBook(new Book());
    review.setUser(new User());
    
    // Simulate an error when trying to save
    doThrow(new RuntimeException("Database error")).when(session).save(review);
    
    // Call the saveReview method
    reviewDAO.saveReview(review);
    
    // Verify that commit was not called
    verify(transaction, never()).commit();
    
    // Ensure the session is closed
    verify(session).close();
}

@Test
public void testSaveReviewNullTransactionException() {
    // Create a Review object to be saved
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("This is a review comment.");
    review.setBook(new Book());
    review.setUser(new User());
    
    // Simulate an error when trying to save
    doThrow(new RuntimeException("Database error")).when(session).beginTransaction();
    
    // Call the saveReview method
    reviewDAO.saveReview(review);
    
    // Verify that commit was not called
    verify(transaction, never()).commit();
}

    @Test
    public void testGetReviewById() {
        int reviewId = 1;

        Review review = new Review();
        review.setIdReview(reviewId);
        review.setComment("This is a test review");

        when(session.createQuery("from Review r WHERE r.idReview = :reviewId")).thenReturn(query);
        when(query.setParameter("reviewId", reviewId)).thenReturn(query);
        when(query.uniqueResult()).thenReturn(review);

        Review result = reviewDAO.getReviewById(reviewId);

        verify(session).createQuery("from Review r WHERE r.idReview = :reviewId");
        verify(query).setParameter("reviewId", reviewId);
        verify(query).uniqueResult();
        assertEquals(review, result);
    }
    
    @Test
public void testGetReviewById_Exception() {
    int reviewId = 1; // ID for the review to be retrieved

    // Mock the Session and Query
    Session session = mock(Session.class);
    Query query = mock(Query.class);

    // Setup HibernateUtil to return the mocked session
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.createQuery("from Review r WHERE r.idReview = :reviewId")).thenReturn(query);
    when(query.setParameter("reviewId", reviewId)).thenReturn(query);

    // Simulate an exception when uniqueResult is called
    when(query.uniqueResult()).thenThrow(new RuntimeException("Database error"));

    // Call the method under test
    Review review = reviewDAO.getReviewById(reviewId);

    // Verify that the session and query methods were called
    verify(session).createQuery("from Review r WHERE r.idReview = :reviewId");
    verify(query).setParameter("reviewId", reviewId);
    verify(query).uniqueResult();

    // Ensure the result is null due to the exception
    assertNull(review);

    // Ensure the session is closed
    verify(session).close();
}


    @Test
    public void testGetReviews() {
        int bookId = 1;

        List<Review> reviews = new ArrayList<>();
        Review review1 = new Review();
        review1.setComment("Great book!");
        reviews.add(review1);
        
        Review review2 = new Review();
        review2.setComment("Interesting read.");
        reviews.add(review2);

        when(session.createQuery("from Review r WHERE r.book.idBooks = :bookId")).thenReturn(query);
        when(query.setParameter("bookId", bookId)).thenReturn(query);
        when(query.list()).thenReturn(reviews);

        List<Review> result = reviewDAO.getReviews(bookId);

        verify(session).createQuery("from Review r WHERE r.book.idBooks = :bookId");
        verify(query).setParameter("bookId", bookId);
        verify(query).list();
        assertEquals(reviews, result);
    }

    @Test
public void testUpdateReview() {
    // Create a Review object to be updated
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("Updated review comment");
    review.setBook(new Book()); // Assuming you have a Book object
    review.setUser(new User()); // Assuming you have a User object

    // Setup mocks for the session and transaction
    when(session.beginTransaction()).thenReturn(transaction);
    when(session.getTransaction()).thenReturn(transaction);

    // Call the updateReview method
    reviewDAO.updateReview(review);

    // Verify that the update and commit methods were called
    verify(session).update(review);
    verify(transaction).commit();

    // Ensure the session is closed after the operation
    verify(session).close();
}

@Test
public void testUpdateReviewException() {
    // Create a Review object to be updated
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("Updated review comment");
    review.setBook(new Book());
    review.setUser(new User());

    // Simulate an error when trying to update
    doThrow(new RuntimeException("Database error")).when(session).update(review);

    // Call the updateReview method
    reviewDAO.updateReview(review);

    // Verify that the commit method was not called
    verify(transaction, never()).commit();

    // Ensure that the session is closed
    verify(session).close();
}

@Test
public void testUpdateReviewNullTransactionException() {
    // Create a Review object to be updated
    Review review = new Review();
    review.setIdReview(1);
    review.setComment("Updated review comment");
    review.setBook(new Book());
    review.setUser(new User());

    // Simulate an error when trying to update
    doThrow(new RuntimeException("Database error")).when(session).beginTransaction();

    // Call the updateReview method
    reviewDAO.updateReview(review);

    // Verify that the commit method was not called
    verify(transaction, never()).commit();
}

    @Test
public void testGetReviews_Exception() {
    int bookId = 1; // ID for the book whose reviews we want to retrieve

    // Mock the Session and Query
    Session session = mock(Session.class);
    Query query = mock(Query.class);

    // Setup HibernateUtil to return the mocked session
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.createQuery("from Review r WHERE r.book.idBooks = :bookId")).thenReturn(query);
    when(query.setParameter("bookId", bookId)).thenReturn(query);

    // Simulate an exception when list() is called
    when(query.list()).thenThrow(new RuntimeException("Database error"));

    // Call the method under test
    List<Review> reviews = reviewDAO.getReviews(bookId);

    // Verify that the session and query methods were called
    verify(session).createQuery("from Review r WHERE r.book.idBooks = :bookId");
    verify(query).setParameter("bookId", bookId);
    verify(query).list();

    // Ensure the result is null due to the exception
    assertNull(reviews);

    // Ensure the session is closed
    verify(session).close();
}


 @Test
    public void testDeleteReview() {
        int reviewIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Review.class, reviewIdToDelete)).thenReturn(new Review()); // Return a Review object that will be deleted

        reviewDAO.deleteReviewById(reviewIdToDelete);

        verify(session).delete(any(Review.class));
        verify(transaction).commit();
        verify(session).close();
    }

    @Test
    public void testDeleteReview_NotFound() {
        int reviewIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Review.class, reviewIdToDelete)).thenReturn(null); // Review not found

        reviewDAO.deleteReviewById(reviewIdToDelete);
        
        verify(session, never()).delete(any(Review.class));
        verify(session).close();
    }

    @Test
    public void testDeleteReview_WithException() {
        int reviewIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Review.class, reviewIdToDelete)).thenThrow(new RuntimeException("Database error")); // Simulate an exception

        reviewDAO.deleteReviewById(reviewIdToDelete);

        verify(transaction).rollback();
        verify(session).close();
    }
    
        @Test
    public void testDeleteReview_WithNullTransactionException() {
        int reviewIdToDelete = 1;

        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error."));

        reviewDAO.deleteReviewById(reviewIdToDelete);
    }

       @Test
    public void testAddReview() {
        // Create a Review object to be saved
        Review review = new Review();
        review.setIdReview(1);
        review.setComment("This is a test review.");
        review.setBook(new Book());
        review.setUser(new User());

        // Set up mock behavior
        when(session.beginTransaction()).thenReturn(transaction);

        // Call the method under test
        reviewDAO.addReview(review);

        // Verify that the save and commit methods were called
        verify(session).save(review);
        verify(transaction).commit();

        // Ensure the session is closed after the operation
        verify(session).close();
    }

    @Test
    public void testAddReviewException() {
        // Create a Review object to be saved
        Review review = new Review();
        review.setIdReview(1);
        review.setComment("This is a test review.");
        review.setBook(new Book());
        review.setUser(new User());

        // Set up mock behavior to throw an exception on save
        when(session.beginTransaction()).thenReturn(transaction);
        doThrow(new RuntimeException("Database error")).when(session).save(review);

        // Call the method under test
        reviewDAO.addReview(review);

        // Verify that commit was not called due to the exception
        verify(transaction, never()).commit();

        // Ensure the session is closed after the operation
        verify(session).close();
    }
    
        @Test
    public void testAddReviewNullTransactionException() {
        // Create a Review object to be saved
        Review review = new Review();
        review.setIdReview(1);
        review.setComment("This is a test review.");
        review.setBook(new Book());
        review.setUser(new User());

        // Set up mock behavior to throw an exception on save
        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error"));
        // Call the method under test
        reviewDAO.addReview(review);

        // Verify that commit was not called due to the exception
        verify(transaction, never()).commit();
    }

    @Test
    public void testGetAllReviews() {
        List<Review> expectedReviews = new ArrayList<>();
        Review review1 = new Review();
        review1.setComment("Great book!");
        expectedReviews.add(review1);
        
        Review review2 = new Review();
        review2.setComment("Interesting read.");
        expectedReviews.add(review2);
        
        when(session.createQuery("from Review")).thenReturn(query);
        when(query.list()).thenReturn(expectedReviews);
        
        List<Review> result = reviewDAO.getAllReviews();
        
        verify(session).createQuery("from Review");
        verify(query).list();
        assertEquals(expectedReviews, result);
    }
    
    @Test
public void testGetAllReviews_Exception() {
    // Mock the Session
    Session session = mock(Session.class);

    // Setup HibernateUtil to return the mocked session
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    // Simulate an exception when creating the query
    when(session.createQuery("from Review")).thenThrow(new RuntimeException("Database error"));

    // Call the method under test
    List<Review> reviews = reviewDAO.getAllReviews();

    // Verify that the session is closed
    verify(session).close();
    
    // Assert that reviews is null due to the exception
    assertNull(reviews);
}

}