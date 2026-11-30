
package carwash;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import carwash.entity.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.LocalTime;

public class Dataseeding {
     public static void seed(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Customer c1=new Customer();
            c1.setCustomerId(1);
            c1.setFname("Ahmed");
            c1.setLname("Ali");
            c1.setVisitPoints(55);
            session.persist(c1);
            
           Customer c2=new Customer();
            c2.setCustomerId(2);
            c2.setFname("Hatem");
            c2.setLname("Mohamed");
            c2.setVisitPoints(70);
            session.persist(c2);
            
            Manager m1=new Manager();
            m1.setManagerId(1);
            m1.setFname("Tamer");
            m1.setLname("Ali");
            m1.setSsn("10");
            m1.setBirthDate(LocalDate.of(2001, 9, 26));
            m1.setHireDate(LocalDate.of(2025, 10, 15));
            session.persist(m1);
            
            Manager m2=new Manager();
            m2.setManagerId(2);
            m2.setFname("Mohsen");
            m2.setLname("Mohamed");
            m2.setSsn("20");
            m2.setBirthDate(LocalDate.of(2002, 9, 20));
            m2.setHireDate(LocalDate.of(2025, 5, 22));
            session.persist(m2);
            
             Car car1=new Car();
            car1.setCarId(1);
            car1.setPlateNumber("3 3 3");
            car1.setModel("sedan");
            car1.setColor("red");
            car1.setSize("Small");
            car1.setCustomer(c1);
            session.persist(car1);
            
            Car car2=new Car();
            car2.setCarId(2);
            car2.setPlateNumber("1 3 5");
            car2.setModel("SUV");
            car2.setColor("black");
            car2.setSize("Large");
            car2.setCustomer(c2);
            session.persist(car2);
            
             Employee e1=new Employee();
            e1.setEmployeeId(100);
            e1.setFname("Shams");
            e1.setLname("Hatem");
            e1.setSalary(new BigDecimal("100000"));
            e1.setBonus(new BigDecimal("80000"));
            e1.setHireDate(LocalDate.of(2023, 9, 19));
            e1.setBirthDate(LocalDate.of(2003, 9, 29));
            e1. setStreet("nagib");
            e1. setCity("nasr city");
            e1.setGovernorate("cairo");
            e1.setManager(m1);
            session.persist(e1);
            
            Employee e2=new Employee();
            e2.setEmployeeId(101);
            e2.setFname("Samaa");
            e2.setLname("Ahmed");
            e2.setSalary(new BigDecimal("19000"));
            e2.setBonus(new BigDecimal("7000"));
            e2.setHireDate(LocalDate.of(2024, 9, 11));
            e2.setBirthDate(LocalDate.of(2000, 1, 29));
            e2. setStreet("eltawel");
            e2. setCity("newcity");
            e2.setGovernorate("giza");
            e2.setManager(m2);
            session.persist(e2);
            
            Appointment a1 = new Appointment();
            a1.setAppointmentId(1);                         
            a1.setCustomer(c1);                             
            a1.setDate(LocalDate.of(2025, 12, 23));
            a1.setCarId(car1.getCarId());
            a1.setTime(LocalTime.of(10, 20)); 
            a1.setStatus("Completed");  
            a1.setCar(car1);
            a1.setEmployee(e1);
            session.persist(a1);

           Appointment a2 = new Appointment();
           a2.setAppointmentId(2);
           a2.setCustomer(c2);
           a2.setDate(LocalDate.of(2022, 3, 19));
           a2.setCarId(car2.getCarId());
           a2.setTime(LocalTime.of(10, 30)); 
           a2.setStatus("Completed");
           a2.setCar(car2);
           a2.setEmployee(e2);
           session.persist(a2);
            
            Payment pay1=new Payment();
            pay1.setPaymentId(10);
            pay1.setAmount(new BigDecimal("8000"));
            pay1.setPaymentDate(LocalDate.of(2026, 10, 15));
            pay1.setPaymentMethod("Cash");
            pay1.setStatus("Paid");
            pay1.setAppointment(a1);
            session.persist(pay1);
            
            Payment pay2=new Payment();
             pay2.setPaymentId(20);
             pay2.setAmount(new BigDecimal("3900"));
             pay2.setPaymentDate(LocalDate.of(2025, 1, 15));
             pay2.setPaymentMethod("Card");
             pay2.setStatus("Paid");
             pay2.setAppointment(a2);
             session.persist(pay2);
             
            Service s1=new Service();
            s1.setServiceId(11);
            s1.setServiceName("wash");
            s1.setDescription("Exterior wash with foam");
            s1.setPrice(new BigDecimal("3090"));
            session.persist(s1);
            
            Service s2=new Service();
            s2.setServiceId(22);
            s2.setServiceName("repair");
            s2.setDescription("Repairing and replacing damaged ");
            s2.setPrice(new BigDecimal("7000"));
            session.persist(s2);
            
            CustomerPhoneId id1 = new CustomerPhoneId();
            id1.setPhone("010123458");        
            CustomerPhone cp1 = new CustomerPhone();
            cp1.setId(id1);
            cp1.setCustomer(c1);                
            session.persist(cp1);

            CustomerPhoneId id2 = new CustomerPhoneId();
            id2.setPhone("011987654");
            CustomerPhone cp2 = new CustomerPhone();
            cp2.setId(id2);
            cp2.setCustomer(c2);
            session.persist(cp2);
            
            AppointmentServiceId asId1 = new AppointmentServiceId();
            asId1.setAppointmentId(a1.getAppointmentId());
            asId1.setServiceId(s1.getServiceId());

            AppointmentService as1 = new AppointmentService();
            as1.setId(asId1);
            as1.setAppointment(a1);
            as1.setService(s1);
            as1.setQuantity(2);
            session.persist(as1);

            AppointmentServiceId asId2 = new AppointmentServiceId();
            asId2.setAppointmentId(a2.getAppointmentId());
            asId2.setServiceId(s2.getServiceId());

            AppointmentService as2 = new AppointmentService();
            as2.setId(asId2);
            as2.setAppointment(a2);
            as2.setService(s2);
            as2.setQuantity(1);
            session.persist(as2);
            
            EmployeePhoneId emp_phone1=new EmployeePhoneId();
            emp_phone1.setEmployeeId(e1.getEmployeeId());
            emp_phone1.setPhone("01129115136");
            
            EmployeePhone ph1=new EmployeePhone();
            ph1.setId(emp_phone1);
            ph1.setEmployee(e1);
            session.persist(ph1);
            
            EmployeePhoneId emp_phone2=new EmployeePhoneId();
            emp_phone2.setEmployeeId(e2.getEmployeeId());
            emp_phone2.setPhone("01155515136");
            
            EmployeePhone ph2=new EmployeePhone();
            ph2.setId(emp_phone2);
            ph2.setEmployee(e2);
            session.persist(ph2);
            
            ReviewId  r1=new ReviewId();
            r1.setAppointmentId(a1.getAppointmentId());
            r1.setReviewId(11);
            
            Review R1=new Review();
            R1.setId(r1);
            R1.setRating(new BigDecimal("5"));
            R1.setComment("Good");
            R1.setReviewDate(LocalDate.of(2026, 10, 16));
            R1.setAppointment(a1);
            R1.setCustomer(c1);
            
            ReviewId  r2=new ReviewId();
            r2.setAppointmentId(a2.getAppointmentId());
            r2.setReviewId(12);
            session.persist(R1);

            Review R2=new Review();
            R2.setId(r2);
            R2.setRating(new BigDecimal("2"));
            R2.setComment("Bad");
            R2.setReviewDate(LocalDate.of(2026, 11, 11));
            R2.setAppointment(a2);
            R2.setCustomer(c2);
            session.persist(R2);
          
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
}
