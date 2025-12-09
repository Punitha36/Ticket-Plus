package com.jspider.config;

import com.jspider.config.DBconfig;
import org.hibernate.Session;

    public class DBconfigTest
    {
        public static void main(String[] args) {
            testDbConnection();
        }
        public static void testDbConnection()
        {
            System.out.println("Testing DB Connection");
            try {
                Session session = DBconfig.getSession();
                session.close();
                DBconfig.shutdown();
                System.out.println("✅ Test DB PASSED");
            }
            catch (Exception ex) {
                System.out.println("❌ Test DB FAILED");
            }
        }
    }
