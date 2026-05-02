
package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Delivery.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            Transaction tx = session.beginTransaction();

            Delivery d = new Delivery("Order1", new Date(), "Shipped", "Hyderabad");
            session.save(d);

            tx.commit();
            System.out.println("Inserted");

            tx = session.beginTransaction();

            Query q = session.createQuery("delete from Delivery where id=?1");
            q.setParameter(1, d.getId());

            int res = q.executeUpdate();
            tx.commit();

            System.out.println("Deleted rows: " + res);

        } finally {
            session.close();
            factory.close();
        }
    }
}
