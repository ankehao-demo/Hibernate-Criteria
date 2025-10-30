# Hibernate Criteria Project

This project demonstrates the use of Hibernate Criteria interface for performing various database operations. The project includes fetching all records, fetching records based on certain conditions, and fetching specific columns using projections.

## Project Structure

- `src/main/java/com/hibernate/criteria/HIbernate_Criteria/App.java`: The main application file where the Hibernate Criteria operations are performed.
- `src/main/java/com/hibernate/criteria/HIbernate_Criteria/Product.java`: The entity class representing the `Product` table in the database.

## What is JPA Criteria API?

The JPA Criteria API is a powerful and flexible way to query the database using a type-safe, object-oriented approach. It's part of the Jakarta Persistence specification and is the modern replacement for Hibernate's deprecated Criteria API. The JPA Criteria API allows developers to build database queries programmatically using Java objects and methods, rather than writing SQL queries directly.

### CriteriaBuilder, CriteriaQuery, and Root

- **CriteriaBuilder**: Factory for creating criteria queries, predicates, and expressions. Obtained from the Session using `getCriteriaBuilder()`.
- **CriteriaQuery**: Represents the query itself and defines the result type. Created using `CriteriaBuilder.createQuery()`.
- **Root**: Represents the entity being queried, similar to the FROM clause in SQL. Created using `CriteriaQuery.from()`.
- Always used to fetch bulk data.
- Cannot be used for DML or any DDL statements.
- Provides type-safe query construction with compile-time checking.

## Operations Performed

### 1. Fetch All Records

The following code fetches all records from the `Product` table:

```java
CriteriaBuilder cb = session.getCriteriaBuilder();
CriteriaQuery<Product> cq = cb.createQuery(Product.class);
Root<Product> root = cq.from(Product.class);
cq.select(root);
List<Product> products = session.createQuery(cq).getResultList();
for(Product product: products) {
    System.out.println(product);
}
```

### 2. Fetch Records Based on Conditions

The following code fetches records based on certain conditions using predicates:

```java
CriteriaBuilder cb = session.getCriteriaBuilder();
CriteriaQuery<Product> cq = cb.createQuery(Product.class);
Root<Product> root = cq.from(Product.class);

// Uncomment one of the following lines to apply the desired predicate
// cq.select(root).where(cb.equal(root.get("productId"), 1));
// cq.select(root).where(cb.greaterThan(root.get("productId"), 3));
// cq.select(root).where(cb.lessThan(root.get("productId"), 3));
// cq.select(root).where(cb.between(root.get("productId"), 2, 3));
// cq.select(root).where(cb.like(root.get("productName"), "watch"));

List<Product> products = session.createQuery(cq).getResultList();
for(Product product: products) {
    System.out.println(product);
}
```

### 3. Fetch Specific Columns Using Projections

The following code fetches specific columns using the `select()` method:

```java
CriteriaBuilder cb = session.getCriteriaBuilder();
CriteriaQuery<String> cq = cb.createQuery(String.class);
Root<Product> root = cq.from(Product.class);
cq.select(root.get("productName"));

List<String> products = session.createQuery(cq).getResultList();
System.out.println("Fetching productNames");
for(String product: products) {
    System.out.println(product);
}

CriteriaBuilder cb2 = session.getCriteriaBuilder();
CriteriaQuery<Integer> cq2 = cb2.createQuery(Integer.class);
Root<Product> root2 = cq2.from(Product.class);
cq2.select(root2.get("productPrice"));

List<Integer> productPrices = session.createQuery(cq2).getResultList();
System.out.println("Fetching productPrice");
for(Integer price: productPrices) {
    System.out.println(price);
}
```

## How to Run the Project

1. Ensure you have a MySQL database set up with a `Product` table.
2. Update the Hibernate configuration file (`hibernate.cfg.xml`) with your database connection details.
3. Compile and run the `App.java` file.

## Conclusion

This project demonstrates the usage of JPA Criteria API with Hibernate 6 for performing various database operations. The JPA Criteria API provides a type-safe, flexible, and readable way to build queries programmatically, and is the modern standard for criteria-based queries in Java persistence.
