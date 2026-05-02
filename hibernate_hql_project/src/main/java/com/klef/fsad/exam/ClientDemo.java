package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        Session s = sf.openSession();
        Transaction t = s.beginTransaction();

        Service obj = new Service();
        obj.id = 1;
        obj.name = "Repair";
        obj.date = new Date();
        obj.status = "Pending";
        s.save(obj);

        t.commit();
        s.close();

        s = sf.openSession();
        t = s.beginTransaction();

        Query q = s.createQuery("update Service set name=:n, status=:s where id=:i");
        q.setParameter("n", "Maintenance");
        q.setParameter("s", "Completed");
        q.setParameter("i", 1);

        q.executeUpdate();

        t.commit();
        s.close();
        sf.close();
    }
}
