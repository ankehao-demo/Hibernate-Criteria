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

		CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

		//1.fetch operation
		CriteriaQuery<Product> criteriaQuery = criteriaBuilder.createQuery(Product.class);
		Root<Product> root = criteriaQuery.from(Product.class);
		criteriaQuery.select(root);
		
		List<Product> products = session.createQuery(criteriaQuery).getResultList();
		for(Product product: products) {
			System.out.println(product);
		}

		
		//2.fetch operation for particular data using Predicates
		CriteriaQuery<Product> criteriaQuery1 = criteriaBuilder.createQuery(Product.class);
		Root<Product> root1 = criteriaQuery1.from(Product.class);
		criteriaQuery1.select(root1);
		
		//criteriaQuery1.where(criteriaBuilder.equal(root1.get("productId"), 1));
		//criteriaQuery1.where(criteriaBuilder.greaterThan(root1.get("productId"), 3));
		//criteriaQuery1.where(criteriaBuilder.lessThan(root1.get("productId"), 3));
		//criteriaQuery1.where(criteriaBuilder.between(root1.get("productId"), 2, 3));
		//criteriaQuery1.where(criteriaBuilder.like(root1.get("productName"), "watch"));
		
		List<Product> products1 = session.createQuery(criteriaQuery1).getResultList();
		for(Product product: products1) {
			System.out.println(product);
		}

		//3.fetch operation for particular data using Selection 
		CriteriaQuery<String> criteriaQuery2 = criteriaBuilder.createQuery(String.class);
		Root<Product> root2 = criteriaQuery2.from(Product.class);
		criteriaQuery2.select(root2.get("productName"));

		List<String> products2 = session.createQuery(criteriaQuery2).getResultList();
		System.out.println("Fetching productNames");
		for(String product: products2) {
			System.out.println(product);
		}
		
		CriteriaQuery<Integer> criteriaQuery3 = criteriaBuilder.createQuery(Integer.class);
		Root<Product> root3 = criteriaQuery3.from(Product.class);
		criteriaQuery3.select(root3.get("productPrice"));

		List<Integer> products3 = session.createQuery(criteriaQuery3).getResultList();
		System.out.println("Fetching productPrice");
		for(Integer product: products3) {
			System.out.println(product);
		}
		

		

		tran.commit();
		session.close();
		sf.close();


	}
}
