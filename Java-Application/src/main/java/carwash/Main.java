
package carwash;

import org.flywaydb.core.Flyway;

public class Main {

    public static void main(String[] args) {

        Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/carwash", "postgres", "cw83")
                .baselineOnMigrate(true)
                .load()
                .migrate();

        HibernateUtil.getSessionFactory();

        System.out.println("Connected to PostgreSQL successfully.");

        Dataseeding.seed(HibernateUtil.getSessionFactory());

        CustomerOperations manager = new CustomerOperations();

        manager.updateCustomer(1, 101);

        manager.deleteCustomer(2);

        HibernateUtil.shutdown();
    }
}