package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProductDAO {

    public List<Product> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery("from Product", Product.class).list();
        session.close();
        return list;
    }

    // Sort by price ASC
    public List<Product> sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "from Product order by price asc", Product.class).list();
        session.close();
        return list;
    }

    // Sort by price DESC
    public List<Product> sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "from Product order by price desc", Product.class).list();
        session.close();
        return list;
    }

    // Sort by quantity DESC
    public List<Product> sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "from Product order by quantity desc", Product.class).list();
        session.close();
        return list;
    }

    // Name length > given value
    public List<Product> nameLengthGreater(int len) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "from Product where length(name) > :len", Product.class)
                .setParameter("len", len)
                .list();
        session.close();
        return list;
    }

    // Limit results
    public List<Product> limitResults(int limit) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery("from Product", Product.class)
                .setMaxResults(limit)
                .list();
        session.close();
        return list;
    }
}