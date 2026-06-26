package BEAN;

import com.example.bean.BooksBean;
import com.example.dao.BookDAO;
import com.example.model.Book;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.when;
import org.mockito.runners.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class BooksBeanTest {
    @InjectMocks
    private BooksBean booksBean;
    
    @Mock
    private BookDAO mockBookDAO;

    @Before
    public void setUp() {
        booksBean = new BooksBean();
        mockBookDAO = Mockito.mock(BookDAO.class);
        booksBean.setBookDAO(mockBookDAO);
    }

    @Test
    public void testInitLoadsAllBooksWhenNoGenreSelected() {
        List<Book> mockBooks = new ArrayList<>();
        mockBooks.add(new Book("Book 1", "Author 1", 2021, "Synopsis 1"));
        mockBooks.add(new Book("Book 2", "Author 2", 2022, "Synopsis 2"));

        when(mockBookDAO.getAllBooks()).thenReturn(mockBooks);
        
        booksBean.init(); 
        assertNotNull(booksBean.getBookList());
    }

    @Test
    public void testLoadBooksByGenre() {
        booksBean.setSelectedGenre("Fiction");
        
        List<Book> mockFictionBooks = new ArrayList<>();
        mockFictionBooks.add(new Book("Fiction Book 1", "Author 1", 2021, "Synopsis 1"));
        
        when(mockBookDAO.getBooksByGenre("Fiction")).thenReturn(mockFictionBooks);
        
        booksBean.loadBooks();  
        assertEquals(1, booksBean.getBookList().size()); 
        assertEquals("Fiction Book 1", booksBean.getBookList().get(0).getTitle()); 
    }

    @Test
    public void testLoadBooksWhenNoGenreSelected() {
        booksBean.setSelectedGenre(null);
        
        List<Book> mockAllBooks = new ArrayList<>();
        mockAllBooks.add(new Book("Book 1", "Author 1", 2021, "Synopsis 1"));
        mockAllBooks.add(new Book("Book 2", "Author 2", 2022, "Synopsis 2"));

        when(mockBookDAO.getAllBooks()).thenReturn(mockAllBooks);
        
        booksBean.loadBooks(); 
        assertEquals(2, booksBean.getBookList().size());
    }

    @Test
    public void testGettersAndSetters() {
        booksBean.setSelectedGenre("Non-Fiction");
        assertEquals("Non-Fiction", booksBean.getSelectedGenre());

        List<Book> newBookList = new ArrayList<>();
        booksBean.setBookList(newBookList);
        assertEquals(newBookList, booksBean.getBookList());
    }
    
     @Test
    public void testGetBookDAO() {
        BookDAO bookDAO = booksBean.getBookDAO();

        assertNotNull("BookDAO should not be null", bookDAO);
    }
    
}
