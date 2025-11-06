package com.student;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.student.entity.Student;
import com.student.util.HibernateUtil;

public class Main {
    public static void main(String[] args) {

        // CREATE
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student st = new Student("Ayush", "Noida");
        session.save(st);
        tx.commit();
        session.close();
        System.out.println("Inserted!");

        // READ
        session = HibernateUtil.getSessionFactory().openSession();
        Student s = session.get(Student.class, 1);
        System.out.println("Fetched: " + s);
        session.close();

        // UPDATE
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        s.setCity("Delhi");
        session.update(s);
        tx.commit();
        session.close();
        System.out.println("Updated!");

        // DELETE
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        session.delete(s);
        tx.commit();
        session.close();
        System.out.println("Deleted!");
    }
}
