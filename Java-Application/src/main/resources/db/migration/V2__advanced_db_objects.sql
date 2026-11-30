
ALTER TABLE public."Customer" ADD COLUMN "Notes" VARCHAR(255);


CREATE INDEX idx_appointment_customer_date
    ON public."Appointment" ("Customer_ID", "Date");

CREATE VIEW public.vw_appointment_details AS
SELECT a."Appointment_ID",
       a."Date"  AS appointment_date,
       a."Time"  AS appointment_time,
       a."Status" AS appointment_status,
       c."Customer_ID",
       c."Fname" || ' ' || c."Lname" AS customer_name,
       p."Amount",
       p."Payment_Method",
       p."Status" AS payment_status
FROM public."Appointment" a
JOIN public."Customer" c ON c."Customer_ID" = a."Customer_ID"
LEFT JOIN public."Payment" p ON p."Appointment_ID" = a."Appointment_ID";


CREATE MATERIALIZED VIEW public.mv_customer_revenue AS
SELECT c."Customer_ID",
       c."Fname" || ' ' || c."Lname" AS customer_name,
       COUNT(a."Appointment_ID")     AS total_appointments,
       COALESCE(SUM(p."Amount") FILTER (WHERE p."Status" = 'Paid'), 0) AS total_paid
FROM public."Customer" c
LEFT JOIN public."Appointment" a ON a."Customer_ID" = c."Customer_ID"
LEFT JOIN public."Payment" p ON p."Appointment_ID" = a."Appointment_ID"
GROUP BY c."Customer_ID", c."Fname", c."Lname";

CREATE UNIQUE INDEX idx_mv_customer_revenue_id
    ON public.mv_customer_revenue ("Customer_ID");


CREATE FUNCTION public.fn_customer_total_paid(p_customer_id INT)
RETURNS NUMERIC AS $$
    SELECT COALESCE(SUM(p."Amount"), 0)
    FROM public."Payment" p
    JOIN public."Appointment" a ON a."Appointment_ID" = p."Appointment_ID"
    WHERE a."Customer_ID" = p_customer_id
      AND p."Status" = 'Paid';
$$ LANGUAGE sql;


CREATE PROCEDURE public.sp_complete_appointment(p_appointment_id INT)
LANGUAGE plpgsql AS $$
DECLARE
    v_customer_id INT;
BEGIN
    UPDATE public."Appointment"
    SET "Status" = 'Completed'
    WHERE "Appointment_ID" = p_appointment_id
      AND "Status" <> 'Completed'
    RETURNING "Customer_ID" INTO v_customer_id;

    IF v_customer_id IS NULL THEN
        RAISE EXCEPTION 'Appointment % not found or already completed', p_appointment_id;
    END IF;

    UPDATE public."Customer"
    SET "Visit_Points" = "Visit_Points" + 1
    WHERE "Customer_ID" = v_customer_id;

    REFRESH MATERIALIZED VIEW public.mv_customer_revenue;
END;
$$;