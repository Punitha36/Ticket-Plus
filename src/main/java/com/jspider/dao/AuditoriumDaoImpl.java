package com.jspider.dao;

import com.jspider.config.DBconfig;
import com.jspider.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class AuditoriumDaoImpl implements AuditoriumDao {


        @Override
        public void addAuditorium(AuditoriumEntity auditoriumEntity) {

            System.out.println("Adding Auditorium");

            Session session = DBconfig.getSession();

            Transaction transaction = session.beginTransaction();

            session.persist(auditoriumEntity);

            transaction.commit();

            session.close();

        }

        @Override
        public AuditoriumEntity getAuditorium(Long audiId) {
            Session session = DBconfig.getSession();

            Transaction transaction = session.beginTransaction();

            AuditoriumEntity auditoriumEntity = session.find(AuditoriumEntity.class,audiId);

            transaction.commit();

            session.close();

            return auditoriumEntity;
        }

        @Override
        public void updateAuditorium(Long audiId) {

        }

        @Override
        public void deleteAuditorium(Long audiId) {

        }
    }


