package com.hibernate.criteria.HIbernate_Criteria;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class App 
{
	public static void main( String[] args )
	{
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tran = session.beginTransaction();

		// JPA Criteria API (replaces deprecated Hibernate Criteria API)

		// 1. Fetch all products
		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery<Product> cq = cb.createQuery(Product.class);
		Root<Product> root = cq.from(Product.class);
		cq.select(root);
		
		List<Product> products = session.createQuery(cq).getResultList();
		System.out.println("Fetching all products:");
		for(Product product: products) {
			System.out.println(product);
		}

		
		// 2. Fetch operation for particular data using predicates (replaces Restrictions)
		CriteriaBuilder cb1 = session.getCriteriaBuilder();
		CriteriaQuery<Product> cq1 = cb1.createQuery(Product.class);
		Root<Product> root1 = cq1.from(Product.class);
		cq1.select(root1);
		
		// Examples of predicates (equivalent to old Restrictions):
		// cq1.where(cb1.equal(root1.get("productId"), 1));           // Restrictions.eq
		// cq1.where(cb1.greaterThan(root1.get("productId"), 3));     // Restrictions.gt
		// cq1.where(cb1.lessThan(root1.get("productId"), 3));        // Restrictions.lt
		// cq1.where(cb1.between(root1.get("productId"), 2, 3));      // Restrictions.between
		// cq1.where(cb1.like(root1.get("productName"), "watch"));    // Restrictions.like
		
		List<Product> products1 = session.createQuery(cq1).getResultList();
		System.out.println("\nFetching products with predicates:");
		for(Product product: products1) {
			System.out.println(product);
		}

		// 3. Fetch operation for particular columns using projections
		CriteriaBuilder cb2 = session.getCriteriaBuilder();
		
		// Fetch productName only
		CriteriaQuery<String> cqName = cb2.createQuery(String.class);
		Root<Product> rootName = cqName.from(Product.class);
		cqName.select(rootName.get("productName"));

		List<String> products2 = session.createQuery(cqName).getResultList();
		System.out.println("\nFetching productNames:");
		for(String product: products2) {
			System.out.println(product);
		}
		
		// Fetch productPrice only
		CriteriaQuery<Integer> cqPrice = cb2.createQuery(Integer.class);
		Root<Product> rootPrice = cqPrice.from(Product.class);
		cqPrice.select(rootPrice.get("productPrice"));

		List<Integer> products3 = session.createQuery(cqPrice).getResultList();
		System.out.println("\nFetching productPrice:");
		for(Integer product: products3) {
			System.out.println(product);
		}
		

		tran.commit();
		session.close();
		sf.close();


	}
}
