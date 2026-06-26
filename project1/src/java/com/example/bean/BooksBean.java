package com.example.bean;

import com.example.dao.BookDAO;
import com.example.model.Book;
import com.example.model.Genre;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.view.ViewScoped;
/*import com.example.model.BookService;*/


@ManagedBean
@ViewScoped
public class BooksBean implements Serializable {
    private String selectedGenre;
    private List<Book> bookList;
    private BookDAO bookDAO; // disini kita inisialisasi property bookDAO untuk berinteraksi dgn tablel book di db

    @PostConstruct
    public void init() {
        bookList = new ArrayList<>();
        bookDAO = new BookDAO();
        bookList = bookDAO.getAllBooks(); 
        loadBooks();
    }

    // Load existing books from the database
    public void loadBooks() {
        if (selectedGenre == null) {
            bookList = bookDAO.getAllBooks();
        } else {
            bookList = bookDAO.getBooksByGenre(selectedGenre);
        }
    }

    public List<Book> getBookList() {
        return bookList;
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }

    public String getSelectedGenre() {
        return selectedGenre;
    }

    public void setSelectedGenre(String selectedGenre) {
        this.selectedGenre = selectedGenre;
    }

    
    
    public BookDAO getBookDAO() {
        return bookDAO;
    }

    public void setBookDAO(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }
    
   
}

