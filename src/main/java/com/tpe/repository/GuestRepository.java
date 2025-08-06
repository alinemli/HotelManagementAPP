package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.domain.Guest;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class GuestRepository {

    private Session session;

    //ÖDEV
    public Guest findById(long id) {
        Guest guest =null;
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            guest =session.get(Guest.class,id);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return guest;
    }

    //ÖDEV
    public List<Guest> findAll() {
        List<Guest> guests =new ArrayList<>();
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            guests =session.createQuery("FROM Guest").getResultList();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return guests;
    }

    //9-c
    public void saveOrUpdate(Guest guest) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx= session.beginTransaction();
            session.saveOrUpdate(guest);//insert into t_guest() fakat idsi tabloda varsa update set...
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    public void delete(Guest guest) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx= session.beginTransaction();
            session.delete(guest);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
