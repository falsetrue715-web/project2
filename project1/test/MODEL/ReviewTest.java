package MODEL;

import com.example.model.Book;
import com.example.model.Review;
import com.example.model.User;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReviewTest {

    private Review review;
    private Book book;
    private User user;

    @Before
    public void setUp() {
        book = new Book();
        book.setIdBooks(1);
        book.setTitle("Test Book");

        user = new User();
        user.setIdUser(1);
        user.setUsername("testUser");

        review = new Review(book, user, "Great Book!");
    }

    @Test
    public void testGetIdReview() {
        review.setIdReview(1);
        assertEquals(Integer.valueOf(1), review.getIdReview());
    }

    @Test
    public void testGetBook() {
        assertEquals(book, review.getBook());
    }

    @Test
    public void testGetUser() {
        assertEquals(user, review.getUser());
    }

    @Test
    public void testGetComment() {
        assertEquals("Great Book!", review.getComment());
    }

    @Test
    public void testSetComment() {
        review.setComment("Amazing!");
        assertEquals("Amazing!", review.getComment());
    }
    
     @Test
    public void testReviewConstructor() {
        // Create dummy Book and User objects
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Some Book Title");

        User user = new User();
        user.setIdUser(1);
        user.setUsername("TestUser");

        // Create Review object using the constructor
        Review review = new Review(book, user);

        // Assert that the book and user in the Review object are set correctly
        assertEquals(book, review.getBook());
        assertEquals(user, review.getUser());
    }

}
