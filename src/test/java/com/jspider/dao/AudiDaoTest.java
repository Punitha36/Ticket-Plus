package com.jspider.dao;

import com.jspider.entity.AuditoriumEntity;

public class AudiDaoTest {

        public static void main(String[] args) {
            addAuditoriumTest();
        }
        public static void addAuditoriumTest()
        {
            System.out.println("Testing ADD Auditorium");
            try {

                AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();

                AuditoriumEntity auditoriumEntity = new AuditoriumEntity();

                auditoriumEntity.setName("AUDI-1");
                auditoriumEntity.setSeatColumns(20L);
                auditoriumEntity.setSeatRows(40L);
                auditoriumDao.addAuditorium(auditoriumEntity);

                System.out.println("✅ADD Auditorium Test PASSED");
            }
            catch (Exception ex) {
                System.err.println("❌ADD Auditorium Test FAILED on branch punitha");
                ex.printStackTrace();
            }
        }
    }


