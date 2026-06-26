package com.example.bean;

import com.example.dao.BookDAO;
import com.example.dao.GenreDAO;
import com.example.model.Genre;
import com.example.model.Book;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.servlet.http.Part;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

@ManagedBean
@ViewScoped
public class AdminBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private int idBooks;
    private String title;
    private String author;
    private Integer yearOfPublication;
    private int id_genre;
    private String name_genre;
    private String synopsis;
    private Part coverImagePart;
    private List<Book> bookList;
    private List<Genre> genreList;
    private BookDAO bookDAO = new BookDAO();
    private GenreDAO genreDAO = new GenreDAO();
    private Connection connection;
    private String searchKeyword;
    private List<Book> filteredBookList;

    @PostConstruct
    public void init() {
        bookList = new ArrayList<>();
        genreList = new ArrayList<>();
        //refreshBookList();
        loadGenres();
        loadBooks();
        filteredBookList = new ArrayList<>(bookList);
    }

    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
        filterBooks();
    }

    public void filterBooks() {
        if (bookList == null) {
            bookList = new ArrayList<>(); // Avoid NPE by initializing if null
        }

        if (searchKeyword == null || searchKeyword.isEmpty()) {
            filteredBookList = new ArrayList<>(bookList); 
        } else {
            filteredBookList = new ArrayList<>();
            for (Book book : bookList) {
                if (book.getTitle().toLowerCase().contains(searchKeyword.toLowerCase())) {
                    filteredBookList.add(book); 
                }
            }
        }
    }

    public List<Book> getBookList() {
        return filteredBookList; 
    }

    public void loadBooks() {
        this.bookList = bookDAO.getAllBooks();
        filteredBookList = new ArrayList<>(bookList); 
    }

    // Add a new book to the database
    public void addBook() {
        Genre genre = genreDAO.getGenreById(id_genre);
        Book newBook = new Book(title, author, yearOfPublication, synopsis);
        newBook.setGenre(genre);

        if (coverImagePart != null) {
            String imagePath = saveCoverImage(coverImagePart);
            newBook.setCoverImagePath(imagePath); 
        }

        bookDAO.saveBook(newBook);
        loadBooks(); 
    }

    private String saveCoverImage(Part imagePart) {
        return ""; 
    }

    public void loadGenres() {
        genreList = genreDAO.getAllGenres();
    }

  // Delete a book from the database
  public void refreshBookList() {
 this.bookList = bookDAO.getAllBooks();
}
   public void deleteBook(int idBooks) {
    System.out.println("Attempting to delete book with ID: " + idBooks);
    Book bookToDelete = bookDAO.getBookById(idBooks); 
    if (bookToDelete != null) {
        bookDAO.deleteBook(idBooks);
        refreshBookList();
        System.out.println("Book deleted successfully.");
    } else {
        System.out.println("No book found with ID: " + idBooks);
    }
}


    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(Integer yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public int getGenre() {
        return id_genre;
    }

    public void setGenre(int genre) {
        this.id_genre = genre;
    }

    public String getNameGenre() {
        return name_genre;
    }

    public void setNameGenre(String name_genre) {
        this.name_genre = name_genre;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public Part getCoverImagePart() {
        return coverImagePart;
    }

    public void setCoverImagePart(Part coverImagePart) {
        this.coverImagePart = coverImagePart;
    }

    public List<Genre> getGenreList() {
        return genreList;
    }

    public void setGenreList(List<Genre> genreList) {
        this.genreList = genreList;
    }
}
