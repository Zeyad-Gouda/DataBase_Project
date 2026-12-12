--
-- PostgreSQL database dump
--


-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

-- Started on 2026-12-12 03:22:07

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

CREATE FUNCTION public.get_customer_total_paid(x integer) RETURNS numeric
    LANGUAGE plpgsql
    AS $$
DECLARE
    paid NUMERIC := 0;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM customer WHERE customer_id = x) THEN
        RAISE EXCEPTION 'Customer % does not exist', x;
    END IF;

    SELECT COALESCE(SUM(base_amount - discount_amount), 0)
    INTO paid
    FROM payment
    WHERE customer_id = x
      AND payment_status = 'completed';

    RETURN paid;
END;
$$;

CREATE PROCEDURE public.set_package_status(IN id integer, IN new_status character varying)
    LANGUAGE plpgsql
    AS $$
BEGIN
    UPDATE package
    SET package_status = new_status
    WHERE package_id = id;
END;
$$;

CREATE VIEW public.age_of_employee AS
 SELECT employee_id,
    name,
    date_of_birth,
    (EXTRACT(year FROM age((CURRENT_DATE)::timestamp with time zone, (date_of_birth)::timestamp with time zone)))::integer AS age
   FROM public.employees
   ORDER BY employee_id;

CREATE MATERIALIZED VIEW public.service_summary AS
 SELECT service.service_name,
    count(package.package_id) AS total_packages,
    sum(package.package_price) AS total_price
   FROM (public.service
     JOIN public.package ON ((package.service_id = service.service_id)))
  GROUP BY service.service_name
  ORDER BY (sum(package.package_price)) DESC
  WITH NO DATA;
