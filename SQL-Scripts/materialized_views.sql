CREATE MATERIALIZED VIEW Service_Statistics_MV AS
SELECT
    s."Service_ID",
    s."Service_Name",
    s."Price",
    COUNT(DISTINCT aps."Appointment_ID") AS Total_Requests,
    AVG(r."Rating") AS Average_Rating
FROM "Service" s

JOIN "Appointment_Service" aps
ON s."Service_ID" = aps."Service_ID"

LEFT JOIN "Review" r
ON aps."Appointment_ID" = r."Appointment_ID"

GROUP BY
    s."Service_ID",
    s."Service_Name",
    s."Price"

ORDER BY Total_Requests DESC;




CREATE MATERIALIZED VIEW Monthly_Revenue_MV AS
SELECT
    TO_CHAR("Payment_Date", 'YYYY-MM') AS Revenue_Month,
    SUM("Amount") AS Total_Revenue
FROM "Payment"
WHERE "Status" = 'Paid'
GROUP BY
    TO_CHAR("Payment_Date", 'YYYY-MM');