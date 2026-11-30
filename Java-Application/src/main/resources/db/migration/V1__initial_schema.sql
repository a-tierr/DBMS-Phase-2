-- V1: initial schema

CREATE TABLE public."Appointment" (
    "Appointment_ID" integer NOT NULL,
    "Car_ID" integer NOT NULL,
    "Customer_ID" integer NOT NULL,
    "Date" date NOT NULL,
    "Employee_ID" integer NOT NULL,
    "Time" time(6) without time zone NOT NULL,
    "Status" character varying(255) DEFAULT 'Pending'::character varying NOT NULL,
    CONSTRAINT "Appointment_Status_check" CHECK ((("Status")::text = ANY ((ARRAY['Pending'::character varying, 'In Progress'::character varying, 'Completed'::character varying, 'Cancelled'::character varying])::text[])))
);

CREATE TABLE public."Appointment_Service" (
    "Appointment_ID" integer NOT NULL,
    "Quantity" integer DEFAULT 1 NOT NULL,
    "Service_ID" integer NOT NULL,
    CONSTRAINT "Appointment_Service_Quantity_check" CHECK (("Quantity" > 0))
);

CREATE TABLE public."Car" (
    "Car_ID" integer NOT NULL,
    "Customer_ID" integer NOT NULL,
    "Color" character varying(255),
    "Model" character varying(255) NOT NULL,
    "Plate_Number" character varying(255) NOT NULL,
    "Size" character varying(255),
    CONSTRAINT "Car_Size_check" CHECK ((("Size")::text = ANY ((ARRAY['Small'::character varying, 'Medium'::character varying, 'Large'::character varying])::text[])))
);

CREATE TABLE public."Customer" (
    "Customer_ID" integer NOT NULL,
    "Visit_Points" integer DEFAULT 0 NOT NULL,
    "Fname" character varying(255) NOT NULL,
    "Lname" character varying(255) NOT NULL,
    CONSTRAINT "Customer_Visit_Points_check" CHECK (("Visit_Points" >= 0))
);

CREATE TABLE public."Customer_Phone" (
    "Customer_ID" integer NOT NULL,
    "Phone" character varying(255) NOT NULL
);

CREATE TABLE public."Employee" (
    "Birth_Date" date NOT NULL,
    "Bonus" numeric(38,2) DEFAULT 0,
    "Employee_ID" integer NOT NULL,
    "Hire_Date" date NOT NULL,
    "Manager_ID" integer,
    "Salary" numeric(38,2) NOT NULL,
    "City" character varying(255),
    "Fname" character varying(255) NOT NULL,
    "Governorate" character varying(255),
    "Lname" character varying(255) NOT NULL,
    "Street" character varying(255),
    CONSTRAINT "Employee_Bonus_check" CHECK (("Bonus" >= (0)::numeric)),
    CONSTRAINT "Employee_Salary_check" CHECK (("Salary" > (0)::numeric)),
    CONSTRAINT "Employee_check" CHECK (("Hire_Date" > "Birth_Date"))
);

CREATE TABLE public."Employee_Phone" (
    "Employee_ID" integer NOT NULL,
    "Phone" character varying(255) NOT NULL
);

CREATE TABLE public."Manager" (
    "Birth_Date" date NOT NULL,
    "Hire_Date" date NOT NULL,
    "Manager_ID" integer NOT NULL,
    "Fname" character varying(255) NOT NULL,
    "Lname" character varying(255) NOT NULL,
    "SSN" character varying(255) NOT NULL,
    CONSTRAINT "Manager_check" CHECK (("Hire_Date" > "Birth_Date"))
);

CREATE TABLE public."Payment" (
    "Amount" numeric(38,2) NOT NULL,
    "Appointment_ID" integer NOT NULL,
    "Payment_Date" date NOT NULL,
    "Payment_ID" integer NOT NULL,
    "Payment_Method" character varying(255) NOT NULL,
    "Status" character varying(255) DEFAULT 'Paid'::character varying NOT NULL,
    CONSTRAINT "Payment_Amount_check" CHECK (("Amount" > (0)::numeric)),
    CONSTRAINT "Payment_Payment_Method_check" CHECK ((("Payment_Method")::text = ANY ((ARRAY['Cash'::character varying, 'Card'::character varying, 'Wallet'::character varying])::text[]))),
    CONSTRAINT "Payment_Status_check" CHECK ((("Status")::text = ANY ((ARRAY['Paid'::character varying, 'Refunded'::character varying])::text[])))
);

CREATE TABLE public."Review" (
    "Appointment_ID" integer NOT NULL,
    "Customer_ID" integer NOT NULL,
    "Rating" numeric(38,2) NOT NULL,
    "Review_Date" date NOT NULL,
    "Review_ID" integer NOT NULL,
    "Comment" character varying(255),
    CONSTRAINT "Review_Rating_check" CHECK ((("Rating" >= (1)::numeric) AND ("Rating" <= (5)::numeric)))
);

CREATE TABLE public."Service" (
    "Price" numeric(38,2) NOT NULL,
    "Service_ID" integer NOT NULL,
    "Description" character varying(255),
    "Service_Name" character varying(255) NOT NULL,
    CONSTRAINT "Service_Price_check" CHECK (("Price" > (0)::numeric))
);

-- ===================== Primary keys and unique constraints =====================

ALTER TABLE ONLY public."Appointment"
    ADD CONSTRAINT "Appointment_Appointment_ID_Customer_ID_key" UNIQUE ("Appointment_ID", "Customer_ID");

ALTER TABLE ONLY public."Appointment_Service"
    ADD CONSTRAINT "Appointment_Service_pkey" PRIMARY KEY ("Appointment_ID", "Service_ID");

ALTER TABLE ONLY public."Appointment"
    ADD CONSTRAINT "Appointment_pkey" PRIMARY KEY ("Appointment_ID");

ALTER TABLE ONLY public."Car"
    ADD CONSTRAINT "Car_Car_ID_Customer_ID_key" UNIQUE ("Car_ID", "Customer_ID");

ALTER TABLE ONLY public."Car"
    ADD CONSTRAINT "Car_Plate_Number_key" UNIQUE ("Plate_Number");

ALTER TABLE ONLY public."Car"
    ADD CONSTRAINT "Car_pkey" PRIMARY KEY ("Car_ID");

ALTER TABLE ONLY public."Customer_Phone"
    ADD CONSTRAINT "Customer_Phone_pkey" PRIMARY KEY ("Customer_ID", "Phone");

ALTER TABLE ONLY public."Customer"
    ADD CONSTRAINT "Customer_pkey" PRIMARY KEY ("Customer_ID");

ALTER TABLE ONLY public."Employee_Phone"
    ADD CONSTRAINT "Employee_Phone_pkey" PRIMARY KEY ("Employee_ID", "Phone");

ALTER TABLE ONLY public."Employee"
    ADD CONSTRAINT "Employee_pkey" PRIMARY KEY ("Employee_ID");

ALTER TABLE ONLY public."Manager"
    ADD CONSTRAINT "Manager_SSN_key" UNIQUE ("SSN");

ALTER TABLE ONLY public."Manager"
    ADD CONSTRAINT "Manager_pkey" PRIMARY KEY ("Manager_ID");

ALTER TABLE ONLY public."Payment"
    ADD CONSTRAINT "Payment_Appointment_ID_key" UNIQUE ("Appointment_ID");

ALTER TABLE ONLY public."Payment"
    ADD CONSTRAINT "Payment_pkey" PRIMARY KEY ("Payment_ID");

ALTER TABLE ONLY public."Review"
    ADD CONSTRAINT "Review_pkey" PRIMARY KEY ("Appointment_ID", "Review_ID");

ALTER TABLE ONLY public."Service"
    ADD CONSTRAINT "Service_Service_Name_key" UNIQUE ("Service_Name");

ALTER TABLE ONLY public."Service"
    ADD CONSTRAINT "Service_pkey" PRIMARY KEY ("Service_ID");

-- ===================== Foreign keys =====================

ALTER TABLE ONLY public."Employee"
    ADD CONSTRAINT "FK5xr1nieb6thcgjs8upj2miwjb" FOREIGN KEY ("Manager_ID") REFERENCES public."Manager"("Manager_ID") ON DELETE SET NULL;

ALTER TABLE ONLY public."Appointment_Service"
    ADD CONSTRAINT "FK7770jvacbkictrmfv4cmfr1p2" FOREIGN KEY ("Appointment_ID") REFERENCES public."Appointment"("Appointment_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Car"
    ADD CONSTRAINT "FKe0x0h9pas5nnl5ofd9d8si2n9" FOREIGN KEY ("Customer_ID") REFERENCES public."Customer"("Customer_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Appointment"
    ADD CONSTRAINT "FKec58wdym5dg7c94xyk3xpwwpd" FOREIGN KEY ("Customer_ID") REFERENCES public."Customer"("Customer_ID");

ALTER TABLE ONLY public."Employee_Phone"
    ADD CONSTRAINT "FKejg2qpvo1xxc3u2xl6enctun7" FOREIGN KEY ("Employee_ID") REFERENCES public."Employee"("Employee_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Customer_Phone"
    ADD CONSTRAINT "FKhgk6qql6w8dmvkuyfyhgn410e" FOREIGN KEY ("Customer_ID") REFERENCES public."Customer"("Customer_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Review"
    ADD CONSTRAINT "FKiixtqr668rt4f1js1cvwdx84p" FOREIGN KEY ("Customer_ID") REFERENCES public."Customer"("Customer_ID");

ALTER TABLE ONLY public."Review"
    ADD CONSTRAINT "FKisrtsbu00etv1qc3j6eoh3roa" FOREIGN KEY ("Appointment_ID") REFERENCES public."Appointment"("Appointment_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Payment"
    ADD CONSTRAINT "FKkiauie0udlx837d1qv8sean" FOREIGN KEY ("Appointment_ID") REFERENCES public."Appointment"("Appointment_ID") ON DELETE CASCADE;

ALTER TABLE ONLY public."Appointment_Service"
    ADD CONSTRAINT "FKlff7jfwi30lwo5fbnhv3brhmj" FOREIGN KEY ("Service_ID") REFERENCES public."Service"("Service_ID") ON DELETE RESTRICT;

ALTER TABLE ONLY public."Appointment"
    ADD CONSTRAINT "FKpdabnjv0wjpg6c6qirdivyi7d" FOREIGN KEY ("Employee_ID") REFERENCES public."Employee"("Employee_ID") ON DELETE RESTRICT;

-- Composite FK (replaces Hibernate's simple FK on Car_ID):
-- the car of an appointment must belong to the same customer of the appointment.
ALTER TABLE ONLY public."Appointment"
    ADD CONSTRAINT fk_appt_car_customer FOREIGN KEY ("Car_ID", "Customer_ID") REFERENCES public."Car"("Car_ID", "Customer_ID");
