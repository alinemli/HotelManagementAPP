package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.domain.Reservation;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class ReservationRepository {

    private Session session;

    //ÖDEV
    public Reservation findById(long id) {
        Reservation reservation=null;
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            reservation=session.get(Reservation.class,id);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return reservation;
    }

    //ÖDEV
    public List<Reservation> findAll() {
        List<Reservation> reservations =new ArrayList<>();
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            reservations =session.createQuery("FROM Reservation").getResultList();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return reservations;
    }
    //10-c
    public void save(Reservation reservation) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.save(reservation);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    public void delete(Reservation reservation) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.delete(reservation);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }


    public void update(Reservation reservation) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.update(reservation);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
