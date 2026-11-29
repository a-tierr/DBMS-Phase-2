CREATE PROCEDURE Update_AppointmentStatus(IN appointment_id INT, IN new_status VARCHAR(30))
LANGUAGE plpgsql
AS $$
BEGIN

    IF new_status NOT IN ('Pending',  'In Progress', 'Completed', 'Cancelled')
    THEN
        RAISE EXCEPTION 'Invalid status';
    END IF;

    UPDATE "Appointment"
    SET "Status" = new_status
    WHERE "Appointment_ID" = appointment_id;

END;
$$;


CREATE PROCEDURE Add_Customer_VisitPoints(IN customer_id INT, IN points INT)
LANGUAGE plpgsql
AS $$
BEGIN

    IF points < 0 or points = 0 then
        RAISE EXCEPTION 'Points cannot be negative or zero';
    END IF;

    UPDATE "Customer"
    SET "Visit_Points" = "Visit_Points" + points
    WHERE "Customer_ID" = customer_id;

END;
$$;