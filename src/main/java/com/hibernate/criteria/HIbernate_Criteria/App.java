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

		CriteriaBuilder cb = session.getCriteriaBuilder();

		// 1. Fetch all products
		CriteriaQuery<Product> fetchAllQuery = cb.createQuery(Product.class);
		Root<Product> root = fetchAllQuery.from(Product.class);
		fetchAllQuery.select(root);
		
		List<Product> products = session.createQuery(fetchAllQuery).getResultList();
		System.out.println("Fetching all products:");
		for(Product product: products) {
			System.out.println(product);
		}

		
		// 2. Fetch with restrictions (equivalent to Restrictions.eq, gt, lt, between, like)
		CriteriaQuery<Product> restrictionQuery = cb.createQuery(Product.class);
		Root<Product> root1 = restrictionQuery.from(Product.class);
		restrictionQuery.select(root1);
		
		// Example restrictions (uncomment to use):
		// restrictionQuery.where(cb.equal(root1.get("productId"), 1));           // eq
		// restrictionQuery.where(cb.greaterThan(root1.get("productId"), 3));     // gt
		// restrictionQuery.where(cb.lessThan(root1.get("productId"), 3));        // lt
		// restrictionQuery.where(cb.between(root1.get("productId"), 2, 3));      // between
		// restrictionQuery.where(cb.like(root1.get("productName"), "%watch%"));  // like
		
		List<Product> products1 = session.createQuery(restrictionQuery).getResultList();
		System.out.println("\nFetching products with restrictions:");
		for(Product product: products1) {
			System.out.println(product);
		}

		// 3. Fetch specific columns using projections
		// Fetch productName
		CriteriaQuery<String> nameQuery = cb.createQuery(String.class);
		Root<Product> root2 = nameQuery.from(Product.class);
		nameQuery.select(root2.get("productName"));

		List<String> products2 = session.createQuery(nameQuery).getResultList();
		System.out.println("\nFetching productNames:");
		for(String productName: products2) {
			System.out.println(productName);
		}
		
		// Fetch productPrice
		CriteriaQuery<Integer> priceQuery = cb.createQuery(Integer.class);
		Root<Product> root3 = priceQuery.from(Product.class);
		priceQuery.select(root3.get("productPrice"));

		List<Integer> products3 = session.createQuery(priceQuery).getResultList();
		System.out.println("\nFetching productPrices:");
		for(Integer productPrice: products3) {
			System.out.println(productPrice);
		}
		

		tran.commit();
		session.close();
		sf.close();


	}
}
