package MODEL;

import com.example.model.Book;
import com.example.model.Genre;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.HashSet;
import java.util.Set;

public class GenreTest {
    private Genre genre;

    @Before
    public void setUp() {
        // Inisialisasi objek Genre sebelum setiap test
        genre = new Genre();
    }

    @Test
    public void testGetIdGenre() {
        // Menguji getter untuk idGenre
        Integer expectedId = 1;
        genre.setIdGenre(expectedId);
        assertEquals(expectedId, genre.getIdGenre());
    }

    @Test
    public void testSetIdGenre() {
        // Menguji setter untuk idGenre
        Integer expectedId = 2;
        genre.setIdGenre(expectedId);
        assertEquals(expectedId, genre.getIdGenre());
    }

    @Test
    public void testGetNameGenre() {
        // Menguji getter untuk nameGenre
        String expectedName = "Fiction";
        genre.setNameGenre(expectedName);
        assertEquals(expectedName, genre.getNameGenre());
    }

    @Test
    public void testSetNameGenre() {
        // Menguji setter untuk nameGenre
        String expectedName = "Non-Fiction";
        genre.setNameGenre(expectedName);
        assertEquals(expectedName, genre.getNameGenre());
    }

    @Test
    public void testGetBooks() {
        // Menguji getter untuk books
        Set<Book> expectedBooks = new HashSet<>();
        genre.setBooks(expectedBooks);
        assertEquals(expectedBooks, genre.getBooks());
    }

    @Test
    public void testSetBooks() {
        // Menguji setter untuk books
        Set<Book> expectedBooks = new HashSet<>();
        genre.setBooks(expectedBooks);
        assertEquals(expectedBooks, genre.getBooks());
    }

    @Test
    public void testConstructorWithName() {
        // Menguji constructor dengan parameter nameGenre
        String expectedName = "Science Fiction";
        Genre genreWithName = new Genre(expectedName);
        assertEquals(expectedName, genreWithName.getNameGenre());
    }

    @Test
    public void testConstructorWithNameAndBooks() {
        // Menguji constructor dengan parameter nameGenre dan books
        String expectedName = "Fantasy";
        Set<Book> expectedBooks = new HashSet<>();
        Genre genreWithNameAndBooks = new Genre(expectedName, expectedBooks);
        assertEquals(expectedName, genreWithNameAndBooks.getNameGenre());
        assertEquals(expectedBooks, genreWithNameAndBooks.getBooks());
    }
}