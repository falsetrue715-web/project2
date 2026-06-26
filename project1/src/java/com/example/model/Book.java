package com.example.model;
// Generated Oct 5, 2024 8:54:07 PM by Hibernate Tools 4.3.1


import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * MALA DHIYAA 
 */
@Entity
@Table(name="book"
    ,catalog="tereliye"
)
public class Book  implements java.io.Serializable {


     private Integer idBooks;
     private Genre genre;
     private String title;
     private String author;
     private Integer yearOfPublication;
     private String synopsis;
     private String image;
     private String coverImagePath;
     private Set<Review> reviews;

    public Book() {
    }

	
    public Book(String title, String author, Integer yearOfPublication, String synopsis) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
        this.synopsis = synopsis;
    }




    @Id 
    @GeneratedValue(strategy=IDENTITY)
    @Column(name="id_books", unique=true, nullable=false)
    public Integer getIdBooks() {
        return this.idBooks;
    }
    
    public void setIdBooks(Integer idBooks) {
        this.idBooks = idBooks;
    }

@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="id_genre")
    public Genre getGenre() {
        return this.genre;
    }
    
    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    
    @Column(name="title", nullable=false)
    public String getTitle() {
        return this.title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    
    @Column(name="author", nullable=false)
    public String getAuthor() {
        return this.author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    @Column(name="year_of_publication", nullable=false, length=4)
    public Integer getYearOfPublication() {
        return this.yearOfPublication;
    }
    
    public void setYearOfPublication(Integer yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    
    @Column(name="synopsis", length=65535)
    public String getSynopsis() {
        return this.synopsis;
    }
    
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    
    @Column(name="image")
    public String getImage() {
        return this.image;
    }
    
    public void setImage(String image) {
        this.image = image;
    }

@OneToMany(fetch=FetchType.LAZY, mappedBy="book")
    public Set<Review> getReviews() {
        return this.reviews;
    }
    
    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }


public void setCoverImagePath(String imagePath) {
    this.coverImagePath = imagePath; 
}

public String getCoverImagePath() {
    return coverImagePath; 
}
}


