package DAO;

import com.example.dao.GenreDAO;
import com.example.model.Genre;
import com.example.util.HibernateUtil;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.junit.After;
import org.junit.AfterClass;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class GenreDAOTest {
    private Integer idGenre;
    private String nameGenre;
    
    private GenreDAO genreDAO;
    private Session session;
    private Query query;
    private Transaction transaction;
    
    public GenreDAOTest() {
    }
    
    @BeforeClass 
    public static void setUpClass() {
        System.out.println("*** Start Testing *****");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("**** End Testing *****");
    }
    
    @Before
    public void setUp() {
        // Mock Session and Query 
        genreDAO = new GenreDAO();
        session = mock(Session.class);
        query = mock(Query.class);
        transaction = mock(Transaction.class);
        
        SessionFactory sessionFactory = mock (SessionFactory.class);
        when(sessionFactory.openSession()).thenReturn(session);
        //inisialisasi GenreDAO dengan session yang di mock
        
        HibernateUtil.setSessionFactory(mock(SessionFactory.class));
        when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
        
        when(session.beginTransaction()).thenReturn(transaction);
        when(query.list()).thenReturn(new ArrayList<Genre>());
        when(session.createQuery(anyString())).thenReturn(query);   
    }
    
    @After 
    public void tearDown() {
        System.out.println("\n");
    }
    
    @Test
     public void testSaveGenre() {
        // Buat objek Genre
        Genre genre = new Genre();
        genre.setIdGenre(1);
        genre.setNameGenre("Fiction");

        // Panggil metode saveGenre
        genreDAO.saveGenre(genre);

        // Verifikasi bahwa metode save dan commit dipanggil
        verify(session).save(genre);
        verify(transaction).commit();
   
     }
     
     @Test
public void testSaveGenre_Exception() {
    // Buat objek Genre
    Genre genre = new Genre();
    genre.setIdGenre(1);
    genre.setNameGenre("Fiction");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);
    
    // Mengatur perilaku session untuk melempar exception saat menyimpan genre
    doThrow(new RuntimeException("Database error")).when(session).save(genre);

    // Panggil metode saveGenre
    genreDAO.saveGenre(genre);

    // Verifikasi bahwa metode save dipanggil
    verify(session).save(genre);
    
    // Memastikan bahwa rollback dipanggil jika terjadi exception
    verify(transaction).rollback();

    // Memastikan bahwa commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}

     @Test
public void testSaveGenre_NullTransaction_Exception() {
    // Buat objek Genre
    Genre genre = new Genre();
    genre.setIdGenre(1);
    genre.setNameGenre("Fiction");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("Database error"));
    
    // Panggil metode saveGenre
    genreDAO.saveGenre(genre);

    // Memastikan bahwa commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}

     
     @Test
     public void testUpdateGenre() {
         Genre genre = new Genre();
         genre.setIdGenre(1);
         genre.setNameGenre("Fiction Updated");

         genreDAO.updateGenre(genre);

         verify(session).update(genre);
         verify(transaction).commit();
   }
     
     @Test
public void testUpdateGenre_Exception() {
    // Buat objek Genre
    Genre genre = new Genre();
    genre.setIdGenre(1);
    genre.setNameGenre("Fiction Updated");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);
    
    // Mengatur perilaku session untuk melempar exception saat mengupdate genre
    doThrow(new RuntimeException("Database error")).when(session).update(genre);

    // Panggil metode updateGenre
    genreDAO.updateGenre(genre);

    // Verifikasi bahwa metode update dipanggil
    verify(session).update(genre);
    
    // Memastikan bahwa rollback dipanggil karena terjadi exception
    verify(transaction).rollback();

    // Memastikan bahwa commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}


     @Test
public void testUpdateGenre_NullTransaction_Exception() {
    // Buat objek Genre
    Genre genre = new Genre();
    genre.setIdGenre(1);
    genre.setNameGenre("Fiction Updated");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("Database error"));
    
    // Panggil metode updateGenre
    genreDAO.updateGenre(genre);

    // Verifikasi bahwa metode update dipanggil
    verify(session).update(genre);    
}
     
     
     @Test
     public void testGetGenreById() {
         int genreId = 1;
         
         Genre mockGenre = new Genre();
         mockGenre.setIdGenre(genreId);
         mockGenre.setNameGenre("Fiction");
         
         when(session.get(Genre.class, genreId)).thenReturn(mockGenre);

         Genre genre = genreDAO.getGenreById(genreId);
         verify(session).get(Genre.class, genreId);
         assertNotNull(genre); // Pastikan genre tidak null
         assertEquals(mockGenre.getIdGenre(), genre.getIdGenre()); // Pastikan ID genre sama
         assertEquals(mockGenre.getNameGenre(), genre.getNameGenre()); // Pastikan nama genre sama
    }
     
     @Test
public void testGetGenreById_Exception() {
    int genreId = 1;

    // Membuat simulasi sesi menggunakan mock
    Session session = mock(Session.class);
    
    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    
    // Mengatur perilaku session untuk melempar exception saat memanggil get
    when(session.get(Genre.class, genreId)).thenThrow(new RuntimeException("Database error"));

    // Panggil metode getGenreById
    Genre genre = genreDAO.getGenreById(genreId);

    // Verifikasi bahwa metode get dipanggil
    verify(session).get(Genre.class, genreId);
    
    // Pastikan genre adalah null karena terjadi exception
    assertNull(genre);
}


     @Test
     public void testGetAllGenres() {
         List<Genre> mockGenres = new ArrayList<>();
         Genre genre1 = new Genre();
         genre1.setIdGenre(1);
         genre1.setNameGenre("Fiction");
         mockGenres.add(genre1);

         Genre genre2 = new Genre();
         genre2.setIdGenre(2);
         genre2.setNameGenre("Non-Fiction");
         mockGenres.add(genre2);

          // Mengatur perilaku mock untuk query
         org.hibernate.Query mockQuery = mock(org.hibernate.Query.class); // Tanpa parameter generik
         when(session.createQuery("from Genre")).thenReturn(mockQuery);
         when(mockQuery.list()).thenReturn(mockGenres);

          // Panggil metode getAllGenres
         List<Genre> genres = genreDAO.getAllGenres();

         // Verifikasi bahwa metode createQuery dan list dipanggil
         verify(session).createQuery("from Genre");
         verify(mockQuery).list();

         // Verifikasi hasil yang diterima
         assertNotNull(genres); // Pastikan genres tidak null
         assertEquals(2, genres.size()); // Pastikan ukuran list sama dengan jumlah genre mock
         assertEquals(mockGenres.get(0).getNameGenre(), genres.get(0).getNameGenre()); // Pastikan nama genre sama
         assertEquals(mockGenres.get(1).getNameGenre(), genres.get(1).getNameGenre()); // Pastikan nama genre sama
    }
    
     @Test
    public void testGetAllGenres_Exception() {
    // Membuat simulasi sesi menggunakan mock
    Session session = mock(Session.class);
    
    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    
    // Mengatur perilaku session untuk melempar exception saat memanggil createQuery
    when(session.createQuery("from Genre")).thenThrow(new RuntimeException("Database error"));

    // Panggil metode getAllGenres
    List<Genre> genres = genreDAO.getAllGenres();

    // Verifikasi bahwa metode createQuery dipanggil
    verify(session).createQuery("from Genre");
    
    // Pastikan hasilnya adalah null karena terjadi exception
    assertNull(genres);
}

     
     @Test
     public void testDeleteGenreById() {
     int genreId = 1;
 
        Genre mockGenre = new Genre();
        mockGenre.setIdGenre(genreId);
        mockGenre.setNameGenre("Fiction");

       // Mengatur perilaku mock session untuk mengembalikan genre saat diambil
        when(session.get(Genre.class, genreId)).thenReturn(mockGenre);

       // Panggil metode deleteGenreById
        genreDAO.deleteGenreById(genreId);

        // Verifikasi bahwa metode get dan delete dipanggil
        verify(session).get(Genre.class, genreId); // Pastikan genre diambil berdasarkan ID
        verify(session).delete(mockGenre); // Pastikan genre yang diambil dihapus
        verify(transaction).commit(); // Pastikan commit dipanggil
    } 
     
     @Test
public void testDeleteGenreById_Exception() {
    int genreId = 1;

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    // Mengatur perilaku session untuk mengembalikan genre ketika get dipanggil
    Genre mockGenre = new Genre();
    mockGenre.setIdGenre(genreId);
    mockGenre.setNameGenre("Fiction");

    when(session.get(Genre.class, genreId)).thenReturn(mockGenre);
    
    // Mengatur perilaku session untuk melempar exception saat memanggil delete
    doThrow(new RuntimeException("Database error")).when(session).delete(mockGenre);

    // Panggil metode deleteGenreById
    genreDAO.deleteGenreById(genreId);

    // Verifikasi bahwa metode get dipanggil
    verify(session).get(Genre.class, genreId);
    
    // Verifikasi bahwa metode delete dipanggil
    verify(session).delete(mockGenre);
    
    // Memastikan rollback dipanggil karena terjadi exception
    verify(transaction).rollback();

    // Memastikan commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}

     @Test
public void testDeleteGenreById_NullData() {
    int genreId = 1;

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    // Mengatur perilaku session untuk mengembalikan genre ketika get dipanggil
    Genre mockGenre = new Genre();
    mockGenre.setIdGenre(genreId);
    mockGenre.setNameGenre("Fiction");

    when(session.get(Genre.class, genreId)).thenReturn(null);
    
    // Mengatur perilaku session untuk melempar exception saat memanggil delete
    doThrow(new RuntimeException("Database error")).when(session).delete(mockGenre);

    // Panggil metode deleteGenreById
    genreDAO.deleteGenreById(genreId);

    // Verifikasi bahwa metode get dipanggil
    verify(session).get(Genre.class, genreId);
    
    // Verifikasi bahwa metode delete dipanggil
    verify(session).delete(mockGenre);
    
    // Memastikan rollback dipanggil karena terjadi exception
    verify(transaction).rollback();

    // Memastikan commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}

     @Test
public void testDeleteGenreById_NullTransaction_Exception() {
    int genreId = 1;

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("Database error"));

    // Mengatur perilaku session untuk mengembalikan genre ketika get dipanggil
    Genre mockGenre = new Genre();
    mockGenre.setIdGenre(genreId);
    mockGenre.setNameGenre("Fiction");
    
    genreDAO.deleteGenreById(genreId);
}

}