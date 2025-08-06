package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.domain.Hotel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

//room, guest, reservation için de service ve repostiory classlarını oluşturalım:ÖDEV
public class HotelRepository {

    private Session session;

    //1-b
    public void save(Hotel hotel){
      try {
          session= HibernateUtils.getSessionFactory().openSession();
          Transaction tx =session.beginTransaction();
          session.save(hotel);//insert into
          tx.commit();
      }catch (Exception e){
          System.out.println(e.getMessage());
      }finally {
          HibernateUtils.closeSession(session);
      }
    }

    //2-c
    public Hotel findById(long id) {
        Hotel hotel=null;
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            hotel=session.get(Hotel.class,id);//persisted
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);//detached
        }
        return hotel;
    }

    //3-c
    public List<Hotel> findAll() {
        List<Hotel> hotels=new ArrayList<>();
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            hotels=session.createQuery("FROM Hotel").getResultList();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return hotels;
    }

    //7-c
    public void delete(Hotel hotel) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.delete(hotel);//delete from t_hotel where id=?
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
    //8-c
    public void update(Hotel existingHotel) {
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.update(existingHotel);//persisted 1,A,X-->1,B,Y
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
