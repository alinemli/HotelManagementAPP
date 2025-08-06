package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.domain.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class RoomRepository {

    private Session session;

    //4-c
    public void save(Room room) {
        try {
            session=HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.save(room);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    //5-c
    public Room findById(long id) {
        Room room=null;
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            room=session.get(Room.class,id);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return room;
    }

    //6-c
    public List<Room> findAll() {
        List<Room> rooms=new ArrayList<>();
        try {
            session= HibernateUtils.getSessionFactory().openSession();
            //fetch işlemlerinde transaction gerekli değildir, çünkü db'de değişiklik yapılmaz
            rooms=session.createQuery("FROM Room").getResultList();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
        return rooms;
    }

    public void delete(Room room) {
        try {
            session=HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.delete(room);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    public void update(Room existingRoom) {
        try {
            session=HibernateUtils.getSessionFactory().openSession();
            Transaction tx =session.beginTransaction();
            session.update(existingRoom);
            tx.commit();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
