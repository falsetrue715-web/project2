package DAO;

import com.example.dao.UserDAO;
import com.example.model.User;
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
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.mockito.Matchers;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class UserDAOTest {
    private UserDAO userDAO;
    private Session session;
    private Query query;
    private Transaction transaction;
    
     private Integer idUser;
     private String username;
     private String email;
     private String password;
     private String role;
     
     public UserDAOTest() {
     }
     
     @BeforeClass
     public static void setUpClass() {
         System.out.println("**** Start Testing *****");
     }
     
     @AfterClass 
     public static void tearDownClass() {
         System.out.println("******* End Testing *********");
     }
     
     @Before 
     public void setUp() {
       //Mock Session and Query
       userDAO = new UserDAO();
       session = mock(Session.class);
       query = mock(Query.class);
       transaction = mock(Transaction.class);
       
         SessionFactory sessionFactory = mock(SessionFactory.class);
         when(sessionFactory.openSession()).thenReturn(session);
         //inisialisasi UserDAO dengan session yang di mock
         
         HibernateUtil.setSessionFactory(mock(SessionFactory.class));
         when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
         
         when(session.beginTransaction()).thenReturn(transaction);
         when(query.list()).thenReturn(new ArrayList<User>());
         when(session.createQuery(anyString())).thenReturn(query);
       
     }  
     
     @After
     public void tearDown() {
         System.out.println("\n");
     }
     
     //TEST METODE SAVE 
     @Test
     public void testSaveUser() {
    // Membuat objek User dan mengatur nilainya
    User user = new User();
    user.setIdUser(1);
    user.setUsername("testUser");
    user.setEmail("testuser@example.com");
    user.setPassword("password123");
    user.setRole("USER");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    // Panggil metode saveUser
    boolean result = userDAO.saveUser(user);

    // Verifikasi bahwa metode save dan commit dipanggil
    verify(session).save(user);
    verify(transaction).commit();

    // Memastikan bahwa metode saveUser mengembalikan true
    assertTrue(result);
 
  }
     
     
     @Test
public void testSaveUser_Exception() {
    // Membuat objek User dan mengatur nilainya
    User user = new User();
    user.setIdUser(1);
    user.setUsername("testUser");
    user.setEmail("testuser@example.com");
    user.setPassword("password123");
    user.setRole("USER");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);
    
    // Mengatur perilaku session untuk melempar exception saat menyimpan user
    doThrow(new RuntimeException("Database error")).when(session).save(user);

    // Panggil metode saveUser dan tangkap hasilnya
    boolean result = userDAO.saveUser(user);

    // Verifikasi bahwa metode save dipanggil
    verify(session).save(user);
    
    // Memastikan bahwa commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();

    // Memastikan bahwa metode saveUser mengembalikan true meskipun ada exception
    assertTrue(result);
}

     @Test
public void testSaveUser_NullTransaction_Exception() {
    // Membuat objek User dan mengatur nilainya
    User user = new User();
    user.setIdUser(1);
    user.setUsername("testUser");
    user.setEmail("testuser@example.com");
    user.setPassword("password123");
    user.setRole("USER");

    // Membuat simulasi transaksi dan sesi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error"));
    
    // Mengatur perilaku session untuk melempar exception saat menyimpan user
    doThrow(new RuntimeException("Database error")).when(session).save(user);

    // Memastikan bahwa commit tidak dipanggil karena terjadi exception
    verify(transaction, never()).commit();
}

     
     //TEST METODE UPDATE 
     @Test
     public void testUpdateUser() {
    User user = new User();
    user.setIdUser(1);
    user.setUsername("updatedUser");
    user.setEmail("updateduser@example.com");
    user.setPassword("newpassword123");
    user.setRole("ADMIN");

    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);
    userDAO.updateUser(user);

    // Verifikasi bahwa metode update dan commit dipanggil
    verify(session).update(user);
    verify(transaction).commit();
    verify(session).close();
}

@Test
public void testUpdateUserWithException() {
    User user = new User();
    user.setIdUser(1);
    user.setUsername("updatedUser");
    user.setEmail("updateduser@example.com");
    user.setPassword("newpassword123");
    user.setRole("ADMIN");

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    // Simulasi agar session.update(user) melemparkan Exception
    doThrow(new RuntimeException()).when(session).update(user);

    // Panggil metode updateUser
    try {
        userDAO.updateUser(user);
    } catch (Exception e) {
       
    }

    verify(session).update(user);
    verify(transaction).rollback();
    verify(session).close();
  
}

@Test
public void testUpdateUserWithNullTransactionException() {
    User user = new User();
    user.setIdUser(1);
    user.setUsername("updatedUser");
    user.setEmail("updateduser@example.com");
    user.setPassword("newpassword123");
    user.setRole("ADMIN");

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("Db Error"));
    
    userDAO.updateUser(user);

    verify(session).close();  
}

//TEST METODE DELETE 
@Test
public void testDeleteUser() {
    // Simulasi userId yang akan dihapus
    Integer userId = 1;

    // Membuat objek User yang ditemukan
    User user = new User();
    user.setIdUser(userId);

    // Membuat simulasi sesi dan transaksi menggunakan mock
    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    // Simulasi session.get() mengembalikan user yang ditemukan
    when(session.get(User.class, userId)).thenReturn(user);

    // Panggil metode deleteUser
    userDAO.deleteUser(userId);

    // Verifikasi bahwa metode get(), delete(), dan commit() dipanggil
    verify(session).get(User.class, userId);
    verify(session).delete(user);
    verify(transaction).commit();
    
    // Memastikan sesi ditutup setelah transaksi selesai
    verify(session).close();
}

@Test
public void testDeleteUserNotFound() {
    Integer userId = 1;

    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);
    when(session.get(User.class, userId)).thenReturn(null);

    userDAO.deleteUser(userId);

    verify(session).get(User.class, userId);
    verify(session, never()).delete(any(User.class));  
    verify(transaction).commit();
    verify(session).close();
}

@Test
public void testDeleteUserWithException() {
    Integer userId = 1;

    User user = new User();
    user.setIdUser(userId);

    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenReturn(transaction);

    when(session.get(User.class, userId)).thenReturn(user);
    doThrow(new RuntimeException()).when(session).delete(user);

    // Panggil metode deleteUser
    try {
        userDAO.deleteUser(userId);
    } catch (Exception e) {
        
    }
    
    verify(session).get(User.class, userId);
    verify(transaction).rollback();
    verify(session).close();
}

@Test
public void testDeleteUserWithNullTransactionException() {
    Integer userId = 1;

    User user = new User();
    user.setIdUser(userId);

    Session session = mock(Session.class);
    Transaction transaction = mock(Transaction.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.beginTransaction()).thenThrow(new RuntimeException("DB Error."));

    userDAO.deleteUser(userId);
    
    // Panggil metode deleteUser
    verify(session).close();
}

  //TEST METODE GETUSERBYID
   @Test
public void testGetUserById() {
    Integer userId = 1;

    User expectedUser = new User();
    expectedUser.setIdUser(userId);
    expectedUser.setUsername("testUser");
    expectedUser.setEmail("testuser@example.com");
    expectedUser.setPassword("password123");
    expectedUser.setRole("USER");

    Session session = mock(Session.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.get(User.class, userId)).thenReturn(expectedUser);
    
    User actualUser = userDAO.getUserById(userId);

    verify(session).get(User.class, userId);
    assertNotNull(actualUser);
    assertEquals(expectedUser, actualUser);
    verify(session).close();
}

@Test
public void testGetUserByIdUserNotFound() {
    Integer userId = 1;
    
    Session session = mock(Session.class);
    
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.get(User.class, userId)).thenReturn(null);

    User actualUser = userDAO.getUserById(userId);
    
    verify(session).get(User.class, userId);
    assertNull(actualUser);  
    verify(session).close();
}

@Test
public void testGetUserByIdWithException() {
    Integer userId = 1;
    Session session = mock(Session.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.get(User.class, userId)).thenThrow(new RuntimeException());

    User actualUser = null;
    try {
        actualUser = userDAO.getUserById(userId);
    } catch (Exception e) {
    
    }
    
    verify(session).get(User.class, userId);
    verify(session).close();
    assertNull(actualUser);
}

//METODE GETUSERBYUSERNAME 
   @Test
public void testGetUserByUsername() {
    String username = "testUser";

    // Membuat objek User yang ditemukan
    User expectedUser = new User();
    expectedUser.setIdUser(1);
    expectedUser.setUsername(username);
    expectedUser.setEmail("testuser@example.com");
    expectedUser.setPassword("password123");
    expectedUser.setRole("USER");

    // Membuat simulasi sesi dan query menggunakan mock
    Session session = mock(Session.class);
    Query query = mock(Query.class);

    // Mengatur perilaku sessionFactory untuk membuka sesi
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    // Mengatur query untuk mengembalikan user yang diharapkan
    when(session.createQuery("FROM User u WHERE u.username = :username")).thenReturn(query);
    when(query.setParameter("username", username)).thenReturn(query);
    when(query.uniqueResult()).thenReturn(expectedUser);

    // Panggil metode getUserByUsername
    User actualUser = userDAO.getUserByUsername(username);

    // Verifikasi bahwa query dan parameter dijalankan
    verify(session).createQuery("FROM User u WHERE u.username = :username");
    verify(query).setParameter("username", username);
    verify(query).uniqueResult();
    assertNotNull(actualUser);
    assertEquals(expectedUser, actualUser);
    verify(session).close();
}

@Test
public void testGetUserByUsernameUserNotFound() {
    String username = "nonExistentUser";
    
    Session session = mock(Session.class);
    Query query = mock(Query.class);
    
    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);
    when(session.createQuery("FROM User u WHERE u.username = :username")).thenReturn(query);
    when(query.setParameter("username", username)).thenReturn(query);
    when(query.uniqueResult()).thenReturn(null);

    // Panggil metode getUserByUsername
    User actualUser = userDAO.getUserByUsername(username);
    
    verify(session).createQuery("FROM User u WHERE u.username = :username");
    verify(query).setParameter("username", username);
    verify(query).uniqueResult();
    assertNull(actualUser);
    verify(session).close();
}

@Test
public void testGetUserByUsernameWithException() {
    String username = "testUser";
    Session session = mock(Session.class);
    Query query = mock(Query.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    // Simulasi query melempar Exception
    when(session.createQuery("FROM User u WHERE u.username = :username")).thenReturn(query);
    when(query.setParameter("username", username)).thenThrow(new RuntimeException());

    User actualUser = null;
    try {
        actualUser = userDAO.getUserByUsername(username);
    } catch (Exception e) {
        
    }

    // Verifikasi bahwa query dijalankan
    verify(session).createQuery("FROM User u WHERE u.username = :username");
    verify(query).setParameter("username", username);
    verify(session).close();
    assertNull(actualUser);
}

//TEST METODE GET ALL USER
@Test
public void testGetAllUsers() {
    List<User> expectedUsers = new ArrayList<>();
    
    User user1 = new User();
    user1.setIdUser(1);
    user1.setUsername("user1");
    user1.setEmail("user1@example.com");
    user1.setPassword("password1");
    user1.setRole("USER");
    
    User user2 = new User();
    user2.setIdUser(2);
    user2.setUsername("user2");
    user2.setEmail("user2@example.com");
    user2.setPassword("password2");
    user2.setRole("ADMIN");

    expectedUsers.add(user1);
    expectedUsers.add(user2);
    
    Session session = mock(Session.class);
    Query query = mock(Query.class);


    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    when(session.createQuery("FROM User")).thenReturn(query);
    when(query.list()).thenReturn(expectedUsers);

    // Panggil metode getAllUsers
    List<User> actualUsers = userDAO.getAllUsers();

    // Verifikasi bahwa query dan pemanggilan list() dijalankan
    verify(session).createQuery("FROM User");
    verify(query).list();

    // Memastikan daftar pengguna yang diambil sesuai dengan yang diharapkan
    assertNotNull(actualUsers);
    assertEquals(expectedUsers.size(), actualUsers.size());
    assertEquals(expectedUsers, actualUsers);
    verify(session).close();
}

@Test
public void testGetAllUsersEmptyList() {
    List<User> expectedUsers = new ArrayList<>();

    Session session = mock(Session.class);
    Query query = mock(Query.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    when(session.createQuery("FROM User")).thenReturn(query);
    when(query.list()).thenReturn(expectedUsers);

    List<User> actualUsers = userDAO.getAllUsers();

    verify(session).createQuery("FROM User");
    verify(query).list();

    assertNotNull(actualUsers);
    assertTrue(actualUsers.isEmpty());
    verify(session).close();
}

@Test
public void testGetAllUsersWithException() {
    Session session = mock(Session.class);
    Query query = mock(Query.class);

    when(HibernateUtil.getSessionFactory().openSession()).thenReturn(session);

    // Simulasi query melempar Exception
    when(session.createQuery("FROM User")).thenReturn(query);
    when(query.list()).thenThrow(new RuntimeException());

    // Panggil metode getAllUsers dan tangkap pengecualian
    List<User> actualUsers = null;
    try {
        actualUsers = userDAO.getAllUsers();
    } catch (Exception e) {
       
    }

    // Verifikasi bahwa query dijalankan
    verify(session).createQuery("FROM User");
    verify(session).close();
    assertNull(actualUsers);
}




}