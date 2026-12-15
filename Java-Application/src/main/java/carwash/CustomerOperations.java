package carwash;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import carwash.entity.Customer;

public class CustomerOperations {

   private final EntityManagerFactory emf;

public CustomerOperations(EntityManagerFactory emf) {
    this.emf = emf;
}

    // UPDATE CUSTOMER
    public void updateCustomer(int id, int newPoints) {

        EntityManager manager = emf.createEntityManager();

        try {
            manager.getTransaction().begin();

            Customer c1 = manager.find(Customer.class, id);

            if (c1 != null) {
                c1.setVisitPoints(newPoints);
                System.out.println("Customer updated successfully!");
            } else {
                System.out.println("Customer not found!");
            }

            manager.getTransaction().commit();

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            manager.close();
        }
    }

    // DELETE CUSTOMER
    public void deleteCustomer(int id) {

        EntityManager manager = emf.createEntityManager();

        try {
            manager.getTransaction().begin();

            Customer c2 = manager.find(Customer.class, id);

            if (c2 != null) {
                manager.remove(c2);
                System.out.println("Customer deleted successfully!");
            } else {
                System.out.println("Customer not found!");
            }

            manager.getTransaction().commit();

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            manager.close();
        }
    }
}