
package carwash;
import carwash.entity.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.LocalTime;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Dataseeding {
    // " 1 -> 1 "
    public static void insertcustomer(EntityManagerFactory emf, int customerId, String fname,String lname, int visitPoints){
        EntityManager em =emf.createEntityManager();
    try {
        em.getTransaction().begin();
            Customer c=new Customer();
            c.setCustomerId(customerId);
            c.setFname(fname);
            c.setLname(lname);
            c.setVisitPoints(visitPoints);
            em.persist(c);
            
        em.getTransaction().commit();
    } catch (Exception e) {
       if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally { em.close();}
    }
    
    public static void insertmanager(EntityManagerFactory emf, int managerId,String fname, String lname, String ssn,
                                                                            LocalDate birthDate, LocalDate hireDate ){
         EntityManager em =emf.createEntityManager();
    try {
       em.getTransaction().begin();
           Manager m=new Manager();
            m.setManagerId(managerId);
            m.setFname(fname);
            m.setLname(lname);
            m.setSsn(ssn);
            m.setBirthDate(birthDate);
            m.setHireDate(hireDate);
            em.persist(m);

       em.getTransaction().commit();
    } catch (Exception e) {
         if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally { em.close();}
    }
    public static void insertService(EntityManagerFactory emf, int serviceId, String serviceName,
                                                             String des, BigDecimal price) {
    EntityManager em =emf.createEntityManager();
    try {
        em.getTransaction().begin();

        Service s = new Service();
        s.setServiceId(serviceId);
        s.setServiceName(serviceName);
        s.setDescription(des);
        s.setPrice(price);
        em.persist(s);

       em.getTransaction().commit();
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    }  finally { em.close();}
}
    public static  void insertPayment(EntityManagerFactory emf, int paymentId, BigDecimal amount,
                                 LocalDate paymentDate, String paymentMethod,
                                 String status, int appId) {
   EntityManager em =emf.createEntityManager();
    
    try {
        em.getTransaction().begin();

        Appointment appointment = em.find(Appointment.class, appId);
        if (appointment == null) {
            System.out.println("Appointment not found: " + appId);
            em.getTransaction().rollback();
            return;
        }

        Payment p = new Payment();
        p.setPaymentId(paymentId);
        p.setAmount(amount);
        p.setPaymentDate(paymentDate);
        p.setPaymentMethod(paymentMethod);
        p.setStatus(status);
        p.setAppointment(appointment);
        em.persist(p);

        em.getTransaction().commit();
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally { em.close();}
}
   
    //---------------------------------------------------------------------------------------------------------------//
    
    //"1 -> M " DEPEND ON ELFO2
    public static void insertCar(EntityManagerFactory emf, int carId, String plateNumber,
                             String model, String color, String size,int customerId){
        EntityManager em= emf.createEntityManager();
    try {
       em.getTransaction().begin();

        Customer customer = em.find(Customer.class, customerId);
        if (customer == null) {
            System.out.println("Customer not found: " + customerId);
            em.getTransaction().rollback();
      
            return;
        }
           Car car=new Car();
            car.setCarId(carId);
            car.setPlateNumber(plateNumber);
            car.setModel(model);
            car.setColor(color);
            car.setSize(size);
            car.setCustomer(customer);
            em.persist(car);

        em.getTransaction().commit();
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally { em.close();}
    }
    

    public static void insertEmployee(EntityManagerFactory emf, int employeeId, String fname,String lname, BigDecimal salary,BigDecimal bonus,
             LocalDate hireDate, LocalDate birthDate,String street, String city, String gov, int managerId) {
        EntityManager em =emf.createEntityManager();
    try {
        em.getTransaction().begin();
        Manager manager = em.find(Manager.class, managerId);
        if (manager == null) {
            System.out.println("Manager does not exist : " + managerId);
            em.getTransaction().rollback();
            return;
        }
        Employee e = new Employee();
        e.setEmployeeId(employeeId);
        e.setFname(fname);
        e.setLname(lname);
        e.setSalary(salary);
        e.setBonus(bonus);
        e.setHireDate(hireDate);
        e.setBirthDate(birthDate);
        e.setStreet(street);
        e.setCity(city);
        e.setGovernorate(gov);
        e.setManager(manager);
        em.persist(e);

        em.getTransaction().commit();
    } catch (Exception ex) {
         if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        ex.printStackTrace();
    } finally {em.close();}
}
    
   public static void insertAppointment(EntityManagerFactory emf, int appoId, LocalDate date, LocalTime time,
                                           String status, int customerId, int carId, int employeeId) {
    EntityManager em =emf.createEntityManager();
   
    try {
       em.getTransaction().begin();
        Customer customer = em.find(Customer.class, customerId);
        Car car =em.find(Car.class, carId);
        Employee employee = em.find(Employee.class, employeeId);
        if (customer == null || car == null || employee == null) {
            System.out.println("Customer OR Car OR Employee not found");
            em.getTransaction().rollback();
            return;
        }
        Appointment a = new Appointment();
        a.setAppointmentId(appoId);
        a.setDate(date);
        a.setTime(time);
        a.setStatus(status);
        a.setCustomer(customer);
        a.setCarId(car.getCarId());
        a.setCar(car);
        a.setEmployee(employee);
        em.persist(a);

       em.getTransaction().commit();
        System.out.println("Appointment inserted successfully: " + appoId);
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {em.close(); }
}
 //----------------------------------------------------------------------------------------------------------------
   
   //EMBEDDED KEYS "GROUP 3"
   public static void insertCustomerPhone(EntityManagerFactory emf, int customerId, String phone) {
    EntityManager em =emf.createEntityManager();
  
    try {
        em.getTransaction().begin();
        Customer customer = em.find(Customer.class, customerId);
        if (customer == null) {
            System.out.println("Customer not found: " + customerId);
            em.getTransaction().rollback();
            return;
        }
        CustomerPhoneId id = new CustomerPhoneId();
        id.setPhone(phone);

        CustomerPhone cph = new CustomerPhone();
        cph.setId(id);
        cph.setCustomer(customer);
        em.persist(cph);

        em.getTransaction().commit();
        System.out.println("Customer phone inserted successfully: " + phone);
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
        em.close();
    }
   }
    //-------------------------
    public static void insertAppointmentService(EntityManagerFactory emf, int appointmentId,int serviceId, int quantity) {
   EntityManager em =emf.createEntityManager();
   
    try {
       em.getTransaction().begin();

        Appointment appointment = em.find(Appointment.class, appointmentId);
        Service service = em.find(Service.class, serviceId);
        if (appointment == null || service == null) {
            System.out.println("Appointment or Service not found");
            em.getTransaction().rollback();
            return;
        }

        AppointmentServiceId id = new AppointmentServiceId();
        id.setAppointmentId(appointmentId);
        id.setServiceId(serviceId);

      
        AppointmentService as = new AppointmentService();
        as.setId(id);
        as.setAppointment(appointment);
        as.setService(service);
        as.setQuantity(quantity);
        em.persist(as);

        em.getTransaction().commit();
        System.out.println("AppointmentService done : "
                + appointmentId + "   " + serviceId);
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
        em.close();
    }
}
    public static  void insertEmployeePhone(EntityManagerFactory emf, int employeeId, String phone) {
    EntityManager em =emf.createEntityManager();
    
    try {
        em.getTransaction().begin();

        Employee employee = em.find(Employee.class, employeeId);
        if (employee == null) {
            System.out.println("Employee not found: " + employeeId);
            em.getTransaction().rollback();
            return;
        }
        EmployeePhoneId id = new EmployeePhoneId();
        id.setEmployeeId(employeeId);
        id.setPhone(phone);

        EmployeePhone ep = new EmployeePhone();
        ep.setId(id);
        ep.setEmployee(employee);
        em.persist(ep);

        em.getTransaction().commit();
    } catch (Exception e) {
       if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
       em.close();
    }
    }
    public static void insertReview(EntityManagerFactory emf, int reviewId, int appoId,
                                int customerId, BigDecimal rating, String comment,
                                LocalDate reviewDate) {
    EntityManager em =emf.createEntityManager();
     
     try {
       em.getTransaction().begin();

        Appointment app = em.find(Appointment.class, appoId);
        Customer customer = em.find(Customer.class, customerId);
        if (app == null || customer == null) {
            System.out.println("Appointment or Customer not found :( ");
            em.getTransaction().rollback();
            return;
        }

        ReviewId id = new ReviewId();
        id.setAppointmentId(appoId);
        id.setReviewId(reviewId);

        Review r = new Review();
        r.setId(id);
        r.setRating(rating);
        r.setComment(comment);
        r.setReviewDate(reviewDate);
        r.setAppointment(app);
        r.setCustomer(customer);
        em.persist(r);

       em.getTransaction().commit();
        System.out.println("Review inserted : " + reviewId);
    } catch (Exception e) {
         if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
        em.close();
    }
    }
}


 
