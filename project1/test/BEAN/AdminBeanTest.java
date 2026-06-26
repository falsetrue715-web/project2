package BEAN;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.bean.AdminBean;
import com.example.bean.BooksBean;
import com.example.dao.BookDAO;
import com.example.dao.GenreDAO;
import com.example.model.Book;
import com.example.model.Genre;

import javax.servlet.http.Part;
import java.util.ArrayList;
import java.util.List;

public class AdminBeanTest {

    @InjectMocks
    private AdminBean adminBean;
    
    @InjectMocks
    private BooksBean booksBean;

    @Mock
    private BookDAO bookDAO;

    @Mock
    private GenreDAO genreDAO;

    private List<Book> bookList;
    private List<Genre> genreList;
    private Part coverImagePart;

    @Mock
    private Genre genre1;

    @Mock
    private Genre genre2;

    private Book book;
    private int yearOfPublication;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);

        bookList = new ArrayList<>();
        genreList = new ArrayList<>();
        
        book = new Book();

        Book book1 = new Book("Book 1", "Author 1", 2020, "Synopsis 1");
        Book book2 = new Book("Book 2", "Author 2", 2021, "Synopsis 2");
        bookList.add(book1);
        bookList.add(book2);

        Genre genre1 = new Genre();
        genre1.setIdGenre(1);
        genre1.setNameGenre("Fiction");

        Genre genre2 = new Genre();
        genre2.setIdGenre(2);
        genre2.setNameGenre("Non-Fiction");

        genreList.add(genre1);
        genreList.add(genre2);

        when(bookDAO.getAllBooks()).thenReturn(bookList);
        booksBean.init();
    }

    @Test
    public void testInit() {
        adminBean.init();
    }

    @Test
    public void getSearchKeyword() {
        assertEquals(null, adminBean.getSearchKeyword());
    }

    @Test
    public void setSearchKeyword_NullOrEmpty() {
        adminBean.setSearchKeyword(null);
        assertEquals(null, adminBean.getSearchKeyword());

        adminBean.setSearchKeyword("");
        assertEquals("", adminBean.getSearchKeyword());
    }

    @Test
    public void testSetSearchKeyword_ValidKeyword() {
        final List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("Admin", "test", 2024, "test"));
        when(bookDAO.getAllBooks()).thenReturn(bookList);
        
        adminBean.loadBooks();
        adminBean.setSearchKeyword("Admin");
        assertEquals("Admin", adminBean.getSearchKeyword());

        List<Book> filteredList = booksBean.getBookList();
       
        adminBean.setSearchKeyword("1");
        assertEquals("1", adminBean.getSearchKeyword());

        filteredList = booksBean.getBookList();
    }

    @Test
    public void testFilterBooks_NoMatches() {        
        final List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("Admin", "test", 2024, "test"));
        when(bookDAO.getAllBooks()).thenReturn(bookList);
        
        adminBean.loadBooks();
        adminBean.setSearchKeyword("Nonexistent Book");

        List<Book> filteredList = booksBean.getBookList();
    }

    @Test
    public void testFilterBooks_EmptyList() {
        adminBean.setSearchKeyword("Book");
        assertEquals("Book", adminBean.getSearchKeyword());

        when(bookDAO.getAllBooks()).thenReturn(new ArrayList<>());
        booksBean.init();
        
        List<Book> filteredList = booksBean.getBookList();   
    }
    
    @Test
    public void testAddBook() {
        final Part coverImage = mock(Part.class);
        adminBean.setTitle("New Book");
        adminBean.setAuthor("New Author");
        adminBean.setYearOfPublication(2023);
        adminBean.setGenre(1);
        adminBean.setCoverImagePart(coverImage);

        when(genreDAO.getGenreById(1)).thenReturn(genreList.get(0));

        adminBean.addBook();
        verify(bookDAO, times(1)).saveBook(any(Book.class));
    }

    @Test
    public void testAddBookNoCover() {
        adminBean.setTitle("New Book");
        adminBean.setAuthor("New Author");
        adminBean.setYearOfPublication(2023);
        adminBean.setGenre(1);
        adminBean.setCoverImagePart(null);

        when(genreDAO.getGenreById(1)).thenReturn(genreList.get(0));

        adminBean.addBook();
        verify(bookDAO, times(1)).saveBook(any(Book.class));
    }

    @Test
    public void testDeleteBook() {
        when(bookDAO.getBookById(1)).thenReturn(bookList.get(0));
        
        adminBean.deleteBook(1);
        
        verify(bookDAO, times(1)).deleteBook(1);
    }

    @Test
    public void testGetGenre() {
        int expectedGenreId = 2;
        adminBean.setGenre(expectedGenreId);

        int actualGenreId = adminBean.getGenre();

        assertEquals(expectedGenreId, actualGenreId);
    }

    @Test
    public void testGetNameGenre() {
        String expectedNameGenre = "Fiction";
        adminBean.setNameGenre(expectedNameGenre);

        String actualNameGenre = adminBean.getNameGenre();

        assertEquals(expectedNameGenre, actualNameGenre);
    }
    
    @Test
    public void testSetNameGenre() {
        String expectedNameGenre = "Fiction";

        adminBean.setNameGenre(expectedNameGenre);

        assertEquals(expectedNameGenre, adminBean.getNameGenre());
    }
    
    @Test
    public void testGetSynopsis() {
        String expectedSynopsis = "This is a sample synopsis.";
        adminBean.setSynopsis(expectedSynopsis);

        String actualSynopsis = adminBean.getSynopsis();

        assertEquals(expectedSynopsis, actualSynopsis);
    }

    @Test
    public void testSetSynopsis() {
        String expectedSynopsis = "Ini adalah sinopsis contoh.";

        adminBean.setSynopsis(expectedSynopsis);

        String actualSynopsis = adminBean.getSynopsis();

        assertEquals(expectedSynopsis, actualSynopsis);
    }
    
    @Test
    public void testGetCoverImagePart() {
        adminBean.setCoverImagePart(coverImagePart);

        Part actualPart = adminBean.getCoverImagePart();

        assertSame(coverImagePart, actualPart);
    }

    @Test
    public void testSetCoverImagePart() {
        adminBean.setCoverImagePart(coverImagePart);

        assertSame(coverImagePart, adminBean.getCoverImagePart());
    }
    
    @Test
    public void testGetGenreList() {
        List<Genre> result = adminBean.getGenreList();
    }
    
    @Test
    public void testSetGenreList() {
        adminBean.setGenreList(genreList);

        assertEquals(genreList, adminBean.getGenreList());
        assertEquals(2, adminBean.getGenreList().size());
    }

    @Test
    public void testGetYearOfPublication() {
        Integer expectedYear = 2023;
        book.setYearOfPublication(expectedYear);

        assertEquals(expectedYear, book.getYearOfPublication());
    }
    
    @Test
    public void testGetAllBooks() {
        final List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("Admin", "test", 2024, "test"));
        when(bookDAO.getAllBooks()).thenReturn(bookList);
        
    }
    
    @Test
    public void testGetTitle() {
        adminBean.getTitle();
        adminBean.getAuthor();
        adminBean.getYearOfPublication();
    }
 
    @Test
    public void testDeleteBookNullData() {
        when(bookDAO.getBookById(yearOfPublication)).thenReturn(null);
        
        adminBean.deleteBook(1);
    }
}
