package DAO;

import static org.mockito.Mockito.*;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.model.Book;
import com.example.util.HibernateUtil;
import com.example.dao.BookDAO;
import com.example.model.Genre;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.junit.After;
import org.junit.AfterClass;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import org.junit.BeforeClass;


public class BookDAOTest {
    
    private BookDAO bookDAO;
    private Session session;
    private Query query;
    private Transaction transaction; 
    
    private Integer idBooks;
    private Genre genre;
    private String title;
    private String author;
    private String yearOfPublication;
    private String synopsis;
    private String image;
    private String coverImagePath;
   
    public BookDAOTest() {    
    }
    
    @BeforeClass
    public static void setUpClass() {
        System.out.println("******* Start Testing *********");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("******* End Testing ********");
    }
    
    @Before
    public void setUp() {
        //Mock Session and Query
        bookDAO = new BookDAO();
        session = mock(Session.class);
        query = mock(Query.class);
        transaction = mock(Transaction.class);
        
        SessionFactory sessionFactory = mock(SessionFactory.class);
        when(sessionFactory.openSession()).thenReturn(session);
        //inisialisasi BookDAO dengan session yang di mock
        
        HibernateUtil.setSessionFactory(mock(SessionFactory.class));
        when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
        
        when(session.beginTransaction()).thenReturn(transaction);
        when(query.list()).thenReturn(new ArrayList<Book>());
        when(session.createQuery(anyString())).thenReturn(query);
    }
   
    @After
    public void tearDown() {
        System.out.println("\n;");
    }
    
  //TEST METODE SAVE BOOK
   @Test
    public void testSaveBook() {
        // Buat objek Book yang ingin disimpan
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Some Book Title");
        book.setAuthor("Some Author");
        book.setYearOfPublication(2024);
        book.setSynopsis("This is a synopsis of the book.");
        book.setImage("image.jpg");
        book.setCoverImagePath("coverImagePath.jpg");
        
        // Inisialisasi genre dengan yang sudah ada 
        Genre genre = new Genre(); 
        genre.setIdGenre(idBooks);
        genre.setNameGenre("romance"); 
        book.setGenre(genre);

        // Setup mock untuk session dan transaction
        when(session.beginTransaction()).thenReturn(transaction);
        when(session.getTransaction()).thenReturn(transaction);

        // Panggil metode saveBook
        bookDAO.saveBook(book);

        // Verifikasi bahwa metode save dan commit dipanggil
        verify(session).save(book);
        verify(transaction).commit();
        
        // Pastikan sesi ditutup setelah operasi
        verify(session).close();
    }  
    
    @Test
    public void testsaveBookException() {
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Some Book Title");
        book.setAuthor("Some Author");
        book.setYearOfPublication(2024);
        book.setSynopsis("This is a synopsis of the book.");
        book.setImage("image.jpg");
        book.setCoverImagePath("coverImagePath.jpg");
        
        //inisialisasi genre 
        Genre genre = new Genre(); 
        genre.setIdGenre(idBooks);
        genre.setNameGenre("romance"); 
        book.setGenre(genre);
        
        //simulasi kesalahan saat menyimpan
        doThrow(new RuntimeException("Database error")).when(session).save(book);
        
        //panggil metode
        bookDAO.saveBook(book);
        
        //verifikasi bahwa commit tidak di panggil
        verify(transaction, never()).commit();
    }
    
    @Test
    public void testSaveBookTransactionException() {
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Some Book Title");
        book.setAuthor("Some Author");
        book.setYearOfPublication(2024);
        book.setSynopsis("This is a synopsis of the book.");
        book.setImage("image.jpg");
        book.setCoverImagePath("coverImagePath.jpg");
        
        //inisialisasi genre 
        Genre genre = new Genre(); 
        genre.setIdGenre(idBooks);
        genre.setNameGenre("romance"); 
        book.setGenre(genre);
        
        //simulasi kesalahan saat menyimpan
        doThrow(new RuntimeException("Database error")).when(session).beginTransaction();
        
        //panggil metode
        bookDAO.saveBook(book);
        
        //verifikasi bahwa commit tidak di panggil
        verify(transaction, never()).commit();
    }
    
    @Test
    public void testSaveBookTransactionCommitException() {
Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Some Book Title");
        book.setAuthor("Some Author");
        book.setYearOfPublication(2024);
        book.setSynopsis("This is a synopsis of the book.");
        book.setImage("image.jpg");
        book.setCoverImagePath("coverImagePath.jpg");
        
        // Inisialisasi genre dengan yang sudah ada 
        Genre genre = new Genre(); 
        genre.setIdGenre(idBooks);
        genre.setNameGenre("romance"); 
        book.setGenre(genre);

        // Setup mock untuk session dan transaction
        when(session.beginTransaction()).thenReturn(transaction);
        when(session.getTransaction()).thenReturn(transaction);
        doThrow(new RuntimeException("DB Error")).when(transaction).commit();

        // Panggil metode saveBook
        bookDAO.saveBook(book);
    }
    
    //TEST METODE UPDATE BOOK
    @Test
    public void testUpdateBook() {
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Updated Book Title");
        book.setAuthor("Updated Author");
        book.setYearOfPublication(2025);
        book.setSynopsis("Updated synopsis of the book.");
        book.setImage("updated_image.jpg");
        book.setCoverImagePath("updated_coverImagePath.jpg");

        when(session.beginTransaction()).thenReturn(transaction);
        doNothing().when(session).update(book); // Tidak melakukan apa-apa saat update dipanggil

        bookDAO.updateBook(book);

        verify(session).update(book);
        verify(transaction).commit();
        verify(session).close();
    }

    @Test
    public void testUpdateBook_WithException() {
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Book Title");

        when(session.beginTransaction()).thenReturn(transaction);
        doThrow(new RuntimeException("Database error")).when(session).update(book); // Simulasi pengecualian saat update dipanggil

        bookDAO.updateBook(book);
        
        verify(transaction).rollback();
        verify(session).close();
    }
    
        @Test
    public void testUpdateBook_WithNullTransactionException() {
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle("Book Title");

        when(session.beginTransaction()).thenReturn(transaction);
        doThrow(new RuntimeException("Database error")).when(session).beginTransaction(); // Simulasi pengecualian saat update dipanggil

        bookDAO.updateBook(book);
        
        verify(session).close();
    }
    
    
    //TEST METODE DELETE BOOK
    @Test
    public void testDeleteBook() {
        int bookIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookIdToDelete)).thenReturn(new Book()); // Mengembalikan objek Book yang dihapus

        bookDAO.deleteBook(bookIdToDelete);

        verify(session).delete(any(Book.class));
        verify(transaction).commit();
        verify(session).close();
    }

    @Test
    public void testDeleteBook_NotFound() {
        int bookIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookIdToDelete)).thenReturn(null); // Buku tidak ditemukan

        bookDAO.deleteBook(bookIdToDelete);
        
        verify(session, never()).delete(any(Book.class));
        verify(transaction).commit();
        verify(session).close();
    }

    @Test
    public void testDeleteBook_WithException() {
        int bookIdToDelete = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookIdToDelete)).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        bookDAO.deleteBook(bookIdToDelete);

        verify(transaction).rollback();
        verify(session).close();
    }
    
    @Test
    public void testDeleteBook_WithNullTransactionException() {
        int bookIdToDelete = 1;

        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error."));

        bookDAO.deleteBook(bookIdToDelete);

        verify(session).close();
    }
    
    //TEST METODE GETBOOKSBYID 
    @Test
    public void testGetBookById() {
        int bookId = 1;

        Book expectedBook = new Book();
        expectedBook.setIdBooks(bookId);
        expectedBook.setTitle("Book Title");
        expectedBook.setAuthor("Book Author");
        
        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookId)).thenReturn(expectedBook); // Mengembalikan objek Book yang valid

        Book actualBook = bookDAO.getBookById(bookId);
        
        verify(session).get(Book.class, bookId);
        verify(transaction).commit();
        assertEquals(expectedBook, actualBook);
        verify(session).close();
    }

    @Test
    public void testGetBookById_NotFound() {
        int bookId = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookId)).thenReturn(null); // Buku tidak ditemukan

        Book actualBook = bookDAO.getBookById(bookId);

        verify(session).get(Book.class, bookId);
        verify(transaction).commit();
        assertNull(actualBook);
        verify(session).close();
    }

    @Test
    public void testGetBookById_WithException() {
        int bookId = 1;

        when(session.beginTransaction()).thenReturn(transaction);
        when(session.get(Book.class, bookId)).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        Book actualBook = bookDAO.getBookById(bookId);

        verify(transaction).rollback();
        verify(session).close();
    }
    
        @Test
    public void testGetBookById_WithNullTransactionException() {
        int bookId = 1;

        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error."));

        Book actualBook = bookDAO.getBookById(bookId);

        verify(session).close();
    }
    
    //TEST METODE GETALLBOOKS
    @Test
    public void testGetAllBooks() {
        List<Book> expectedBooks = new ArrayList<>();
        Book book1 = new Book();
        book1.setIdBooks(1);
        book1.setTitle("Book One");
        expectedBooks.add(book1);
        
        Book book2 = new Book();
        book2.setIdBooks(2);
        book2.setTitle("Book Two");
        expectedBooks.add(book2);

        when(session.beginTransaction()).thenReturn(transaction);
        Query query = mock(Query.class);
        when(session.createQuery("from Book")).thenReturn(query);
        when(query.list()).thenReturn(expectedBooks); // Mengembalikan daftar buku yang valid
        
        List<Book> actualBooks = bookDAO.getAllBooks();
        
        verify(session).createQuery("from Book");
        verify(transaction).commit();
        assertEquals(expectedBooks, actualBooks);
        verify(session).close();
    }

    @Test
    public void testGetAllBooks_WithException() {
        when(session.beginTransaction()).thenReturn(transaction);
        Query query = mock(Query.class);
        when(session.createQuery("from Book")).thenReturn(query);
        when(query.list()).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getAllBooks();

        verify(transaction).rollback();
        verify(session).close();
        assertNull(actualBooks);
    }
    
    @Test
    public void testGetAllBooks_WithNullTransactionException() {
        when(session.beginTransaction()).thenThrow(new RuntimeException("Database error"));
        Query query = mock(Query.class);
        when(session.createQuery("from Book")).thenReturn(query);
        when(query.list()).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getAllBooks();

        verify(session).close();
        assertNull(actualBooks);
    }
    
    //TEST METODE GETBOOKSBYTITLE 
     @Test
    public void testGetBooksByTitle() {
        String title = "Book One";

        List<Book> expectedBooks = new ArrayList<>();
        Book book = new Book();
        book.setIdBooks(1);
        book.setTitle(title);
        expectedBooks.add(book);
        
        when(session.beginTransaction()).thenReturn(transaction);
        Query query = mock(Query.class);
        when(session.createQuery("from Book where title = :title")).thenReturn(query);
        when(query.setParameter("title", title)).thenReturn(query);
        when(query.list()).thenReturn(expectedBooks); // Mengembalikan daftar buku yang valid

        List<Book> actualBooks = bookDAO.getBooksByTitle(title);

        verify(session).createQuery("from Book where title = :title");
        verify(query).setParameter("title", title);
        verify(transaction).commit();
        assertEquals(expectedBooks, actualBooks);        
        verify(session).close();
    }

    @Test
    public void testGetBooksByTitle_WithException() {
        String title = "Book One";

        when(session.beginTransaction()).thenReturn(transaction);
        Query query = mock(Query.class);
        when(session.createQuery("from Book where title = :title")).thenReturn(query);
        when(query.setParameter("title", title)).thenReturn(query);
        when(query.list()).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getBooksByTitle(title);

        verify(transaction).rollback();
        verify(session).close();
        assertNull(actualBooks);
    }
    
    @Test
    public void testGetBooksByTitle_WithNullTransactionException() {
        String title = "Book One";

        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error"));
        Query query = mock(Query.class);
        when(session.createQuery("from Book where title = :title")).thenReturn(query);
        when(query.setParameter("title", title)).thenReturn(query);
        when(query.list()).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getBooksByTitle(title);

        verify(session).close();
        assertNull(actualBooks);
    }
    
    //TEST METODE GETBOOKSBYGGENRE 
@Test
    public void testGetBooksByGenre() {
        String genre = "Fiction";

        List<Book> expectedBooks = new ArrayList<>();
        Book book = new Book();
        book.setIdBooks(1);
        book.setGenre(new Genre()); // Inisialisasi genre
        book.getGenre().setNameGenre(genre); // Set genre yang diharapkan
        expectedBooks.add(book);
        
        Query query = mock(Query.class);
        when(session.createQuery("FROM Book b WHERE b.genre.nameGenre = :genre")).thenReturn(query);
        when(query.setParameter("genre", genre)).thenReturn(query);
        when(query.list()).thenReturn(expectedBooks); // Mengembalikan daftar buku yang valid

        List<Book> actualBooks = bookDAO.getBooksByGenre(genre);

        verify(session, times(1)).createQuery("FROM Book b WHERE b.genre.nameGenre = :genre");
        verify(query, times(1)).setParameter("genre", genre);
        verify(query, times(1)).list(); // Verifikasi bahwa list() dipanggil satu kali

        assertEquals(expectedBooks, actualBooks);
        verify(session).close();
    }

    @Test
    public void testGetBooksByGenre_WithException() {
        String genre = "Fiction";

        Query query = mock(Query.class);
        when(session.createQuery("FROM Book b WHERE b.genre.nameGenre = :genre")).thenReturn(query);
        when(query.setParameter("genre", genre)).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getBooksByGenre(genre);

        assertNull(actualBooks);
        verify(session).close();
    }
    
    @Test
    public void testGetBooksByGenre_WithNullTransactionException() {
        String genre = "Fiction";

        when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error."));
        Query query = mock(Query.class);
        when(session.createQuery("FROM Book b WHERE b.genre.nameGenre = :genre")).thenReturn(query);
        when(query.setParameter("genre", genre)).thenThrow(new RuntimeException("Database error")); // Simulasi pengecualian

        List<Book> actualBooks = bookDAO.getBooksByGenre(genre);

        assertNull(actualBooks);
        verify(session).close();
    }
}