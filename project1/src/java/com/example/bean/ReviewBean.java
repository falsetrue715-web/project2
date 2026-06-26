package com.example.bean;

import com.example.dao.BookDAO;
import com.example.dao.ReviewDAO;
import com.example.model.Book;
import com.example.model.Review;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.bean.ManagedProperty;
import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

@ManagedBean
@SessionScoped
public class ReviewBean implements java.io.Serializable {
    private int idBooks = 0;
    private int reviewId = 0;
    private Book book;  
    private String comment;
    private List<Review> reviews = new ArrayList<>();
    public ReviewDAO reviewDAO = new ReviewDAO();
    public BookDAO bookDAO = new BookDAO();
   

    @ManagedProperty("#{loginBean}")
    private LoginBean loginBean;

    @PostConstruct
    public void init() {
        if (idBooks > 0) {
            book = bookDAO.getBookById(idBooks);
        }

        if (reviewId > 0) {
            Review review = reviewDAO.getReviewById(reviewId);
            if (review != null) {
                book = review.getBook();
                idBooks = book.getIdBooks();
                comment = review.getComment();
            }
        }

        displayReviews();
    }

    // Getter and Setter for loginBean
   public int getIdBooks() {
    return idBooks;
}

public void setIdBooks(int idBooks) {
    this.idBooks = idBooks;
}

    public LoginBean getLoginBean() {
        return loginBean;
    }

    public void setLoginBean(LoginBean loginBean) {
        this.loginBean = loginBean;
    }

    // Getter and Setter for book
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void loadReviewForEdit(int reviewId) {
        System.out.println(reviewId);
        this.reviewId = reviewId;
        Review review = reviewDAO.getReviewById(reviewId);
        if (review != null) {
            this.comment = review.getComment();
            this.idBooks = review.getBook().getIdBooks();
        }
    }

   public void addReviewToTable() {
       System.out.println(reviewId);
    if (reviewId > 0) {
        Review existingReview = reviewDAO.getReviewById(reviewId);
        if (existingReview != null) {
            existingReview.setComment(comment);
            reviewDAO.updateReview(existingReview);
        } else {
            System.out.println("Review not found for the given reviewId.");
        }
    } else {
        Review newReview = new Review();
        newReview.setBook(bookDAO.getBookById(idBooks));
        newReview.setComment(comment);
        newReview.setUser(loginBean.getUser());
        reviewDAO.addReview(newReview);
    }

    displayReviews();
    clearForm();
}
   
  

   public void displayReviews() {
        reviews = reviewDAO.getAllReviews();  
    }

    public void clearForm() {
        this.reviewId = 0;
        this.comment = "";
        this.idBooks = 0;
    }
    public void setReviewDAO(ReviewDAO reviewDAO) {
    this.reviewDAO = reviewDAO;
}

    public void setBookDAO(BookDAO bookDAO) {
    this.bookDAO = bookDAO;
}


}