package com.arkp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Main {
    public static void  main(String[] args) {
//
        Laptop l1 = new Laptop();
        l1.setLid(2);
        l1.setLname("acer");
        l1.setLram(8);

        Laptop l2 = new Laptop();
        l2.setLid(1);
        l2.setLname("acer");
        l2.setLram(16);

        Student s = new Student();
        s.setRollno(101);
        s.setAge(22);
        s.setName("Abhi Rama Krishna Prasad ");


        l1.setStud(s);
        l2.setStud(s);

        Configuration  cf = new Configuration();
        cf.addAnnotatedClass(com.arkp.Student.class);
        cf.addAnnotatedClass(com.arkp.Laptop.class);
//        cf.addAnnotatedClass(com.arkp.Demo.class);
        cf.configure("hibernate.cfg.xml");

        SessionFactory sf = cf.buildSessionFactory();

        Session session = sf.openSession();
//        Transaction tx = session.beginTransaction();

//        session.persist(l1);           // Create or save data in DB

//        stud =session.get(Student.class,12);   // Fetch the data
        Query query =session.createQuery("from Laptop");
        List<Laptop> res=query.getResultList();


//       Laptop lap= session.get(Laptop.class,1);
       System.out.println(res);



//        session.merge(s);
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(s);


//

//

//        tx.commit();
        session.close();
        sf.close();
//        System.out.println(stud);
    }
}