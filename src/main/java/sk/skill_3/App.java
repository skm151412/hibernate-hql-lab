package sk.skill_3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(new Product(1,"Pen","Stationery",10,50));
        session.persist(new Product(2,"Notebook","Stationery",50,30));
        session.persist(new Product(3,"Mouse","Electronics",500,10));
        session.persist(new Product(4,"Keyboard","Electronics",700,5));
        session.persist(new Product(5,"Bag","Accessories",1200,15));
        session.persist(new Product(6,"Bottle","Accessories",300,0));

        tx.commit();
        session.close();

        Session session2 = factory.openSession();

        List<Product> asc =
                session2.createQuery(
                        "FROM Product ORDER BY price ASC",
                        Product.class
                ).list();

        List<Product> desc =
                session2.createQuery(
                        "FROM Product ORDER BY price DESC",
                        Product.class
                ).list();

        List<Product> qty =
                session2.createQuery(
                        "FROM Product ORDER BY quantity DESC",
                        Product.class
                ).list();

        Query<Product> page1 =
                session2.createQuery("FROM Product", Product.class);
        page1.setFirstResult(0);
        page1.setMaxResults(3);
        List<Product> first3 = page1.list();

        Query<Product> page2 =
                session2.createQuery("FROM Product", Product.class);
        page2.setFirstResult(3);
        page2.setMaxResults(3);
        List<Product> next3 = page2.list();

        Long totalCount =
                session2.createQuery(
                        "SELECT COUNT(*) FROM Product",
                        Long.class
                ).uniqueResult();

        Object[] minMax =
                (Object[]) session2.createQuery(
                        "SELECT MIN(price), MAX(price) FROM Product"
                ).uniqueResult();

        List<Product> likeList =
                session2.createQuery(
                        "FROM Product WHERE name LIKE '%o%'",
                        Product.class
                ).list();

        System.out.println("Total Products: " + totalCount);
        System.out.println("Min Price: " + minMax[0]);
        System.out.println("Max Price: " + minMax[1]);

        session2.close();
        factory.close();
    }
}
