package UTIL;

import com.example.util.HibernateUtil;
import org.hibernate.SessionFactory;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;


public class HibernateUtilTest {

    @Test
    public void testGetSessionFactory() {
        HibernateUtil.getSessionFactory();
    }
}
