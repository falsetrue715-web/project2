package com.example.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name="review"
    ,catalog="tereliye"
)
public class Review  implements java.io.Serializable {
     
     @Id 
     @GeneratedValue(strategy=IDENTITY)
     @Column(name="id_review", unique=true, nullable=false)
     private Integer idReview;
     
     @ManyToOne(fetch=FetchType.LAZY)
     @JoinColumn(name="id_books", nullable=false)
     private Book book;
     
     @ManyToOne(fetch=FetchType.LAZY)
     @JoinColumn(name="id_user", nullable=false)
     private User user;
    
     @Column(name="comment", length=65535)
     private String comment;

    public Review() {
    }

	
    public Review(Book book, User user) {
        this.book = book;
        this.user = user;
    }
    public Review(Book book, User user, String comment) {
       this.book = book;
       this.user = user;
       this.comment = comment;
    }
   

    public Integer getIdReview() {
        return this.idReview;
    }
    
    public void setIdReview(Integer idReview) {
        this.idReview = idReview;
    }


    public Book getBook() {
        return this.book;
    }
    
    public void setBook(Book book) {
        this.book = book;
    }

   
    public User getUser() {
        return this.user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }

    
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
}

 


}
