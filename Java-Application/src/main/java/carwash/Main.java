
package carwash;

import org.flywaydb.core.Flyway;

public class Main {
    public static void main(String[] args) {

Flyway.configure()
      .dataSource("jdbc:postgresql://localhost:5432/carwash", "postgres", "cw83")
      .load()
      .migrate();
        HibernateUtil.getSessionFactory();
        System.out.println("Connected to PostgreSQL successfully.");
        HibernateUtil.shutdown();
    }
}