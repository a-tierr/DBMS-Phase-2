CREATE OR REPLACE VIEW Appointment_Details_V AS
SELECT
    a."Appointment_ID",
    a."Date",
    a."Status",
    c."Fname" || ' ' || c."Lname" AS Customer_Name,
    car."Plate_Number",
    s."Service_Name",
    s."Price",
    e."Fname" AS Employee_Name
FROM "Appointment" a

JOIN "Customer" c
ON a."Customer_ID" = c."Customer_ID"

JOIN "Car" car
ON a."Car_ID" = car."Car_ID"

JOIN "Employee" e
ON a."Employee_ID" = e."Employee_ID"

JOIN "Appointment_Service" aps
ON a."Appointment_ID" = aps."Appointment_ID"

JOIN "Service" s
ON aps."Service_ID" = s."Service_ID";




CREATE OR REPLACE VIEW Customer_Cars_V AS
SELECT
    c."Customer_ID",
    c."Fname",
    c."Lname",
    car."Car_ID",
    car."Plate_Number",
    car."Model",
    car."Color"
FROM "Customer" c

JOIN "Car" car
ON c."Customer_ID" = car."Customer_ID";