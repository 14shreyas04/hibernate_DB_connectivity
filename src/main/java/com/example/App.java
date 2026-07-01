package com.example;

import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.*;
import java.util.List;

public class App
{
    public static void main( String[] args )
    {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

                                    // Inserting rows into the table

        // ManytoOne Mappings
        /*Dept d1 = new Dept();
        Dept d2 = new Dept();
        Dept d3 = new Dept();
        Dept d4 = new Dept();

        d1.setDeptid(101);
        d1.setDeptname("CSE");
        d1.setDeptfloor("2nd floor");

        d2.setDeptid(102);
        d2.setDeptname("ISE");
        d2.setDeptfloor("3nd floor");

        d3.setDeptid(103);
        d3.setDeptname("ECE");
        d3.setDeptfloor("1nd floor");

        d4.setDeptid(104);
        d4.setDeptname("MECH");
        d4.setDeptfloor("4nd floor");

        Student s1 = new Student();
        s1.setRoll_no(1);
        s1.setName("ABC");
        s1.setD(d1);

        Student s2 = new Student();
        s2.setRoll_no(2);
        s2.setName("DEF");
        s2.setD(d1);

        Student s3 = new Student();
        s3.setRoll_no(3);
        s3.setName("PQR");
        s3.setD(d3);

        Student s4 = new Student();
        s4.setRoll_no(4);
        s4.setName("XYZ");
        s4.setD(d2);

        session.persist(d1);
        session.persist(d2);
        session.persist(d3);
        session.persist(d4);

        session.persist(s1);
        session.persist(s2);
        session.persist(s3);
        session.persist(s4); */

                                    // Updating the rows in the table

        /* Student s1 = session.find(Student.class, 2);
        s1.setName("abc"); */

                                    // deleting rows from the table

        /* Student s1 = session.find(Student.class, 3);
        session.remove(s1); */


                                    // HQL

        /* Query query = session.createQuery("from Student");

        int roll = 2;
        Query q1 = session.createQuery("select name from Student where roll_no = ?1");
        q1.setParameter(1, roll);

        List<Student> lst = q1.getResultList();

        System.out.println(lst); */

        Query q = session.createQuery("from Student");
        List<Student> list = q.getResultList();
        for(Student i : list){
            System.out.println(i);
        }
        //tx.commit();

        session.close();
        sf.close();
    }
}
