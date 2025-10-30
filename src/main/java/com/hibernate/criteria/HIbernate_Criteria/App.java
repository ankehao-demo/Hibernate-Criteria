package com.hibernate.criteria.HIbernate_Criteria;

import java.util.List;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
	public static void main( String[] args )
	{
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tran = session.beginTransaction();

		//1.fetch operation
		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery<Product> cq = cb.createQuery(Product.class);
		Root<Product> root = cq.from(Product.class);
		cq.select(root);
		List<Product> products = session.createQuery(cq).getResultList();
		for(Product product: products) {
			System.out.println(product);
		}

		
		//2.fetch operation for particular data using Predicates
		CriteriaBuilder cb1 = session.getCriteriaBuilder();
		CriteriaQuery<Product> cq1 = cb1.createQuery(Product.class);
		Root<Product> root1 = cq1.from(Product.class);
		
		//cq1.select(root1).where(cb1.like(root1.get("productName"), "watch"));
		
		List<Product> products1 = session.createQuery(cq1).getResultList();
		for(Product product: products1) {
			System.out.println(product);
		}

		//3.fetch operation for particular data using Projection 
		CriteriaBuilder cb2 = session.getCriteriaBuilder();
		CriteriaQuery<String> cq2 = cb2.createQuery(String.class);
		Root<Product> root2 = cq2.from(Product.class);
		cq2.select(root2.get("productName"));

		List<String> products2 = session.createQuery(cq2).getResultList();
		System.out.println("Fetching productNames");
		for(String product: products2) {
			System.out.println(product);
		}
		
		CriteriaBuilder cb3 = session.getCriteriaBuilder();
		CriteriaQuery<Integer> cq3 = cb3.createQuery(Integer.class);
		Root<Product> root3 = cq3.from(Product.class);
		cq3.select(root3.get("productPrice"));

		List<Integer> products3 = session.createQuery(cq3).getResultList();
		System.out.println("Fetching productPrice");
		for(Integer product: products3) {
			System.out.println(product);
		}
		

		

		tran.commit();
		session.close();
		sf.close();


	}
}
