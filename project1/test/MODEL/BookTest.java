package MODEL;

import com.example.model.Book;
import com.example.model.Genre;
import com.example.model.Review;
import org.junit.Before; // Import yang diperlukan untuk JUnit 4
import org.junit.Test; // Import untuk JUnit 4
import java.util.HashSet;
import java.util.Set;
import static org.junit.Assert.*; // Import untuk assert di JUnit 4

public class BookTest {
    private Book book;

    @Before
    public void setUp() {
        book = new Book();
        
    }

    @Test
    public void testSetAndGetIdBooks() {
        Integer expectedId = 1;
        book.setIdBooks(expectedId);
        assertEquals(expectedId, book.getIdBooks());
    }

    @Test
    public void testSetAndGetGenre() {
        Genre genre = new Genre(); // Asumsikan Genre adalah kelas lain yang telah ada
        book.setGenre(genre);
        assertEquals(genre, book.getGenre());
    }

    @Test
    public void testSetAndGetTitle() {
        String expectedTitle = "Harry Potter";
        book.setTitle(expectedTitle);
        assertEquals(expectedTitle, book.getTitle());
    }

    @Test
    public void testSetAndGetAuthor() {
        String expectedAuthor = "J.K. Rowling";
        book.setAuthor(expectedAuthor);
        assertEquals(expectedAuthor, book.getAuthor());
    }

    @Test
    public void testSetAndGetYearOfPublication() {
        Integer expectedYear = 1997;
        book.setYearOfPublication(expectedYear);
        assertEquals(expectedYear, book.getYearOfPublication());
    }

    @Test
    public void testSetAndGetSynopsis() {
        String expectedSynopsis = "A young wizard's journey.";
        book.setSynopsis(expectedSynopsis);
        assertEquals(expectedSynopsis, book.getSynopsis());
    }

    @Test
    public void testSetAndGetImage() {
        String expectedImage = "image_path.jpg";
        book.setImage(expectedImage);
        assertEquals(expectedImage, book.getImage());
    }

    @Test
    public void testSetAndGetReviews() {
        Set<Review> expectedReviews = new HashSet<>();
        book.setReviews(expectedReviews);
        assertEquals(expectedReviews, book.getReviews());
    }

    @Test
    public void testSetAndGetCoverImagePath() {
        String expectedCoverImagePath = "cover_image_path.jpg";
        book.setCoverImagePath(expectedCoverImagePath);
        assertEquals(expectedCoverImagePath, book.getCoverImagePath());
    }


}