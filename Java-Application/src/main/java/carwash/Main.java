
package carwash;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import org.flywaydb.core.Flyway;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class Main {

    public static void main(String[] args) {

        Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/carwash", "postgres", "cw83")
                .baselineOnMigrate(true)
                .load()
                .migrate();

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("CarWashHibernate");
        System.out.println("Connected to PostgreSQL successfully.");

       //NO MANY TO MANY
        Dataseeding.insertcustomer(emf, 1, "Shokry", "Ali", 55);
        Dataseeding.insertcustomer(emf, 2, "shokrya", "Mohamed", 70);
        Dataseeding.insertcustomer(emf, 3, "koko", "lolo", 0); 
        Dataseeding.insertmanager(emf, 1, "Tamer", "Ali", "10", LocalDate.of(2001, 9, 26), LocalDate.of(2025, 10, 15));
        Dataseeding.insertmanager(emf, 2, "Mohsen", "Mohamed", "20",LocalDate.of(2002, 9, 20), LocalDate.of(2025, 5, 22));
        Dataseeding.insertService(emf, 11, "wash", "Exterior wash with foam", new BigDecimal("3090"));
        Dataseeding.insertService(emf, 22, "repair", "Repairing and replacing damaged ", new BigDecimal("7000"));
       

        //DEPEND ON (NO MANY TO MANY GROUP )
        Dataseeding.insertCar(emf, 1, "3 3 3", "sedan", "red", "Small", 1);
        Dataseeding.insertCar(emf, 2, "1 3 5", "SUV", "black", "Large", 2);
        Dataseeding.insertEmployee(emf, 100, "Shams", "Hatem", new BigDecimal("100000"), new BigDecimal("80000"),
          LocalDate.of(2023, 9, 19), LocalDate.of(2003, 9, 29), "nagib", "nasr city", "cairo", 1);
        Dataseeding.insertEmployee(emf, 101, "Samaa", "Ahmed", new BigDecimal("19000"), new BigDecimal("7000"),
          LocalDate.of(2024, 9, 11), LocalDate.of(2000, 1, 29), "eltawel", "newcity", "giza", 2);
        Dataseeding.insertAppointment(emf, 1, LocalDate.of(2025, 12, 23), LocalTime.of(10, 20), "Completed", 1, 1, 100);
        Dataseeding.insertAppointment(emf, 2, LocalDate.of(2022, 3, 19), LocalTime.of(10, 30), "Completed", 2, 2, 101);
        
         Dataseeding.insertPayment(emf, 10, new BigDecimal("8000"), LocalDate.of(2026, 10, 15), "Cash", "Paid", 1);
        Dataseeding.insertPayment(emf, 20, new BigDecimal("3900"), LocalDate.of(2025, 1, 15), "Card", "Paid", 2);
        
        
        //EMBEDDED ID
        Dataseeding.insertCustomerPhone(emf, 1, "010123458");
        Dataseeding.insertCustomerPhone(emf, 2, "011987654");
        Dataseeding.insertAppointmentService(emf, 1, 11, 2);
        Dataseeding.insertAppointmentService(emf, 2, 22, 1);
        Dataseeding.insertEmployeePhone(emf, 100, "01129115136");
        Dataseeding.insertEmployeePhone(emf, 101, "01155515136");
        Dataseeding.insertReview(emf, 11, 1, 1, new BigDecimal("5"), "Good", LocalDate.of(2026, 10, 16));
        Dataseeding.insertReview(emf, 12, 2, 2, new BigDecimal("2"), "Bad", LocalDate.of(2026, 11, 11));

        //CREATE/UPDATE/--
       CustomerOperations manager = new CustomerOperations(emf);
        manager.updateCustomer(1, 101);
        manager.deleteCustomer(3);

         emf.close();
    }
}