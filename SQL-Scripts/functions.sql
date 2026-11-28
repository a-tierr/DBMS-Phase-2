
CREATE FUNCTION Get_Employee_Years_Of_Experience(Hire_Date DATE)
RETURNS INT
AS $$

DECLARE
    Years_Of_Experience INT;
BEGIN
    Years_Of_Experience := EXTRACT(YEAR FROM AGE(CURRENT_DATE,Hire_Date));
    RETURN Years_Of_Experience;
END;

$$ LANGUAGE plpgsql;


CREATE FUNCTION Get_Age(Birth_Date DATE)
RETURNS INT
AS $$

DECLARE 
    Age INT;
BEGIN
    Age := EXTRACT (YEAR FROM AGE(CURRENT_DATE, Birth_Date));
    RETURN Age;
END;

$$ LANGUAGE plpgsql;


CREATE FUNCTION Calculate_Appointment_Total_Amount(App_ID INT)
RETURNS DECIMAL
AS $$

DECLARE
    Total_Amount DECIMAL;
BEGIN
    SELECT SUM( "Appointment_Service"."Quantity" * "Service"."Price" )
    INTO Total_Amount
    FROM  "Appointment_Service", "Service" 
    WHERE "Appointment_Service"."Service_ID" = "Service"."Service_ID" and "Appointment_Service"."Appointment_ID" = App_ID;
    
     RETURN Total_Amount;
END;

$$  LANGUAGE plpgsql;
