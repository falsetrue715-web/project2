package BEAN;

import com.example.bean.LoginBean;
import com.example.bean.ReviewBean;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.example.dao.BookDAO;
import com.example.dao.ReviewDAO;
import com.example.model.Book;
import com.example.model.Review;
import com.example.model.User;
import com.example.util.FacesContextWrapper;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;
import org.junit.runner.RunWith;


import javax.faces.context.FacesContext;
import javax.faces.context.ExternalContext;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

import java.util.ArrayList;
import java.util.List;

public class ReviewBeanTest {
    
    private Review review;
    private int reviewId;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @InjectMocks
    private ReviewBean reviewBean;

    @Mock
    private ReviewDAO reviewDAO;

    @Mock
    private BookDAO bookDAO;

    @Mock
    private LoginBean loginBean;
    
    private Review existingReview;

    private Book mockBook;
    private Review mockReview;
    private User dummyUser;

    @Mock
    private FacesContext facesContext;  

    @Mock
    private ExternalContext externalContext;  

 
    
    
    @Before
    public void setUp() {
        reviewBean = new ReviewBean();
        MockitoAnnotations.initMocks(this);

        mockBook = new Book();
        mockBook.setIdBooks(1);
        mockReview = new Review();
        mockReview.setIdReview(1);
        mockReview.setComment("Great book!");
        mockReview.setBook(mockBook);
        
        reviewBean.setReviewDAO(reviewDAO);
        reviewDAO = mock(ReviewDAO.class);
        bookDAO = mock(BookDAO.class); 
        reviewBean = new ReviewBean();
        reviewBean.setReviewDAO(reviewDAO);
        reviewBean.setBookDAO(bookDAO); 


        dummyUser = new User();
        dummyUser.setIdUser(1);
        
         LoginBean loginBean = mock(LoginBean.class);
        when(loginBean.getUser()).thenReturn(dummyUser);
        reviewBean.setLoginBean(loginBean);
        
         reviewBean.setIdBooks(1);
        reviewBean.setComment("Great book!");
        reviewBean.setReviewId(0); 

        existingReview = new Review();
        existingReview.setIdReview(1);
        existingReview.setComment("Old comment");
        existingReview.setBook(new Book());
        existingReview.getBook().setIdBooks(1);
        
        when(loginBean.getUsers()).thenReturn("User1");
        
        review = new Review();
        reviewId = 1; 
        System.setOut(new PrintStream(outContent)); 
        


    }
    
    @After
    public void restoreStream() {
        System.setOut(originalOut);
    }

    @Test
    public void testDisplayReviews() {
        List<Review> mockReviews = new ArrayList<>();
        mockReviews.add(mockReview);
        when(reviewDAO.getAllReviews()).thenReturn(mockReviews);

        reviewBean.displayReviews();

    }
    @Test
public void testInit_WithValidIdBooks() {
    int validIdBooks = 1;
    reviewBean.setIdBooks(validIdBooks);
    Book mockBook = new Book();
    mockBook.setIdBooks(validIdBooks);

    when(bookDAO.getBookById(validIdBooks)).thenReturn(mockBook);
    
    reviewBean.init();

    verify(bookDAO).getBookById(validIdBooks);

    assertEquals(mockBook, reviewBean.getBook());
    assertNotNull(reviewBean.getReviews());
}

@Test
public void testInit_WithValidReviewId() {
    int validReviewId = 1;
    reviewBean.setReviewId(validReviewId);
    Review mockReview = new Review();
    mockReview.setComment("Great book!");
    mockReview.setBook(new Book());
    mockReview.getBook().setIdBooks(2);

    when(reviewDAO.getReviewById(validReviewId)).thenReturn(mockReview);
    
    reviewBean.init();


    assertNotNull(reviewBean.getReviews());
}

@Test
public void testInit_WithValidReviewId_NoData() {
    // Set up reviewId yang valid
    int validReviewId = 1;
    reviewBean.setReviewId(validReviewId);
    Review mockReview = new Review();
    mockReview.setComment("Great book!");
    mockReview.setBook(new Book());
    mockReview.getBook().setIdBooks(2);

    // Mengatur pengembalian reviewDAO untuk reviewId yang valid
    when(reviewDAO.getReviewById(validReviewId)).thenReturn(null);
    
    // Memanggil metode init()
    reviewBean.init();


    assertNotNull(reviewBean.getReviews());
}

@Test
public void testInit_WithInvalidIdBooksAndReviewId() {
    reviewBean.setIdBooks(0);
    reviewBean.setReviewId(0);
    
    reviewBean.init();

    verify(bookDAO, never()).getBookById(anyInt());
    verify(reviewDAO, never()).getReviewById(anyInt());
    assertNotNull(reviewBean.getReviews());
}


@Test
public void testGetIdBooks() {
    int expectedIdBooks = 5;
    reviewBean.setIdBooks(expectedIdBooks);
    
    int actualIdBooks = reviewBean.getIdBooks();
    
    assertEquals(expectedIdBooks, actualIdBooks);
}

@Test
public void testSetIdBooks() {
    int expectedIdBooks = 10;

    reviewBean.setIdBooks(expectedIdBooks);

    assertEquals(expectedIdBooks, reviewBean.getIdBooks());
}

@Test
public void testGetLoginBean() {
    LoginBean expectedLoginBean = mock(LoginBean.class);

    reviewBean.setLoginBean(expectedLoginBean);

    LoginBean actualLoginBean = reviewBean.getLoginBean();

    assertEquals(expectedLoginBean, actualLoginBean);
}

@Test
public void testSetBook() {
    Book mockBook = mock(Book.class);

    reviewBean.setBook(mockBook);

    assertEquals(mockBook, reviewBean.getBook());
}

@Test
public void testGetReviewId() {
    int expectedReviewId = 1;
    reviewBean.setReviewId(expectedReviewId); 

    assertEquals(expectedReviewId, reviewBean.getReviewId());
}

@Test
public void testSetComment() {
    String expectedComment = "This is a test comment";

    reviewBean.setComment(expectedComment);

    assertEquals(expectedComment, reviewBean.getComment());
}

  @Test
    public void testSetReviews() {
        List<Review> expectedReviews = new ArrayList<>();
        
        Review review1 = new Review();
        review1.setComment("Review 1");

        Review review2 = new Review();
        review2.setComment("Review 2");

        expectedReviews.add(review1);
        expectedReviews.add(review2);

        reviewBean.setReviews(expectedReviews);
        
        assertEquals(expectedReviews, reviewBean.getReviews());
    }

      @Test
    public void testLoadReviewForEdit_ReviewExists() {
        int reviewId = 1;

        Review dummyReview = new Review();
        Book dummyBook = new Book();
        dummyBook.setIdBooks(123);
        dummyReview.setBook(dummyBook);
        dummyReview.setComment("Nice book!");

        when(reviewDAO.getReviewById(reviewId)).thenReturn(dummyReview);

        reviewBean.loadReviewForEdit(reviewId);
    }

    @Test
    public void testLoadReviewForEdit_ReviewDoesNotExist() {
        int reviewId = 2;

       
        when(reviewDAO.getReviewById(reviewId)).thenReturn(null);
       
        reviewBean.loadReviewForEdit(reviewId);


    }
    
    @Test
    public void testClearForm() {
        reviewBean.clearForm();

        assertEquals(0, reviewBean.getReviewId());
        assertEquals("", reviewBean.getComment());
        assertEquals(0, reviewBean.getIdBooks());
    }
    
     @Test
    public void testAddNewReview() {
        reviewBean.setIdBooks(1);
        reviewBean.setComment("Great book!");
        reviewBean.setReviewId(0); 
        when(bookDAO.getBookById(1)).thenReturn(new Book()); 

        reviewBean.addReviewToTable();

        verify(reviewDAO).addReview(any(Review.class)); 
    }
    
    @Test
    public void testAddReviewToTable_ExistingReview() {
        // Arrange
        reviewBean.setReviewId(reviewId); 
        reviewBean.setComment("Updated Comment"); 
        review.setComment("Old Comment");
        when(reviewDAO.getReviewById(reviewId)).thenReturn(review); 
        when(loginBean.getUsers()).thenReturn("User1"); 

        reviewBean.addReviewToTable(); 

        assertEquals("Updated Comment", review.getComment());
        verify(reviewDAO).updateReview(review); 
        verify(reviewDAO, never()).addReview(any()); 
    }

    @Test
    public void testAddReviewToTable_NewReview() {
        reviewBean.setReviewId(0); 
        reviewBean.setComment("New Comment"); 
        reviewBean.setIdBooks(1); 
        when(bookDAO.getBookById(1)).thenReturn(new Book()); 
        when(loginBean.getUsers()).thenReturn("User1"); 

        reviewBean.addReviewToTable(); 

        verify(reviewDAO).addReview(any(Review.class)); 
        verify(reviewDAO, never()).updateReview(any());
    }

    @Test
    public void testAddReviewToTable_ReviewNotFound() {
        reviewBean.setReviewId(reviewId); 
        when(reviewDAO.getReviewById(reviewId)).thenReturn(null); 
        when(loginBean.getUsers()).thenReturn("User1"); 

        reviewBean.addReviewToTable();

        String expectedOutput = "Review not found for the given reviewId.\n";
        verify(reviewDAO, never()).updateReview(any()); 
        verify(reviewDAO, never()).addReview(any());
    }

}
