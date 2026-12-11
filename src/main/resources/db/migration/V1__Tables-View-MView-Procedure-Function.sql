--
-- PostgreSQL database dump
--

\restrict g3RV5d886wPzUZviUQCxYaaosqC3hvj4kEOZhT4GFd8KAAynwUCJJ3RQiFmGyRi

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

-- Started on 2026-12-11 10:38:22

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

--
-- TOC entry 237 (class 1255 OID 17932)
-- Name: get_customer_total_paid(integer); Type: FUNCTION; Schema: public; Owner: postgres
--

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


ALTER FUNCTION public.get_customer_total_paid(x integer) OWNER TO postgres;

--
-- TOC entry 238 (class 1255 OID 17933)
-- Name: set_package_status(integer, character varying); Type: PROCEDURE; Schema: public; Owner: postgres
--

CREATE PROCEDURE public.set_package_status(IN id integer, IN new_status character varying)
    LANGUAGE plpgsql
    AS $$
BEGIN
    UPDATE package
    SET package_status = new_status
    WHERE package_id = id;
END;
$$;


ALTER PROCEDURE public.set_package_status(IN id integer, IN new_status character varying) OWNER TO postgres;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 227 (class 1259 OID 17656)
-- Name: employees; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.employees (
    employee_id bigint NOT NULL,
    basesalary double precision,
    bonus double precision,
    date_of_birth date NOT NULL,
    email character varying(255),
    firstname character varying(255),
    lastname character varying(255),
    license_number character varying(255),
    name character varying(255) NOT NULL,
    national_id character varying(255) NOT NULL,
    total_salary double precision NOT NULL,
    department_id bigint,
    supervisor_id bigint,
    branch_id bigint,
    vehicle_id bigint
);


ALTER TABLE public.employees OWNER TO postgres;

--
-- TOC entry 235 (class 1259 OID 17903)
-- Name: age_of_employee; Type: VIEW; Schema: public; Owner: postgres
--

CREATE VIEW public.age_of_employee AS
 SELECT employee_id,
    name,
    date_of_birth,
    (EXTRACT(year FROM age((CURRENT_DATE)::timestamp with time zone, (date_of_birth)::timestamp with time zone)))::integer AS age
   FROM public.employees
  ORDER BY employee_id;


ALTER VIEW public.age_of_employee OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 17606)
-- Name: branch; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.branch (
    branch_id bigint NOT NULL,
    branch_city character varying(255),
    branch_email character varying(255),
    branch_name character varying(255),
    branch_street character varying(255),
    opening_hours character varying(255),
    postal_code bigint,
    manager_id bigint
);


ALTER TABLE public.branch OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 17615)
-- Name: branch_phone; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.branch_phone (
    id bigint NOT NULL,
    branch_phone character varying(255),
    branch_id bigint NOT NULL
);


ALTER TABLE public.branch_phone OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 17614)
-- Name: branch_phone_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.branch_phone_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.branch_phone_id_seq OWNER TO postgres;

--
-- TOC entry 5166 (class 0 OID 0)
-- Dependencies: 220
-- Name: branch_phone_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.branch_phone_id_seq OWNED BY public.branch_phone.id;


--
-- TOC entry 222 (class 1259 OID 17623)
-- Name: customer; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.customer (
    customer_id integer NOT NULL,
    city character varying(50) NOT NULL,
    email character varying(80) NOT NULL,
    first_name character varying(50) NOT NULL,
    governorate character varying(50) NOT NULL,
    last_name character varying(50) NOT NULL,
    postal_code character varying(20) NOT NULL,
    street character varying(100) NOT NULL
);


ALTER TABLE public.customer OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 17636)
-- Name: customer_phone; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.customer_phone (
    customer_id integer NOT NULL,
    phone_number character varying(30) NOT NULL
);


ALTER TABLE public.customer_phone OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 17641)
-- Name: departments; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.departments (
    department_id bigint NOT NULL,
    department_name character varying(255),
    manager_id bigint,
    branch_id bigint
);


ALTER TABLE public.departments OWNER TO postgres;

--
-- TOC entry 226 (class 1259 OID 17648)
-- Name: employee_phone; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.employee_phone (
    id bigint NOT NULL,
    employee_phone character varying(255),
    employee_id bigint NOT NULL
);


ALTER TABLE public.employee_phone OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 17647)
-- Name: employee_phone_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.employee_phone_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.employee_phone_id_seq OWNER TO postgres;

--
-- TOC entry 5167 (class 0 OID 0)
-- Dependencies: 225
-- Name: employee_phone_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.employee_phone_id_seq OWNED BY public.employee_phone.id;


--
-- TOC entry 229 (class 1259 OID 17669)
-- Name: offered_at; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.offered_at (
    id bigint NOT NULL,
    branch_id bigint,
    service_id bigint
);


ALTER TABLE public.offered_at OWNER TO postgres;

--
-- TOC entry 228 (class 1259 OID 17668)
-- Name: offered_at_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.offered_at_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.offered_at_id_seq OWNER TO postgres;

--
-- TOC entry 5168 (class 0 OID 0)
-- Dependencies: 228
-- Name: offered_at_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.offered_at_id_seq OWNED BY public.offered_at.id;


--
-- TOC entry 230 (class 1259 OID 17676)
-- Name: package; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.package (
    package_id integer NOT NULL,
    package_dimensions character varying(50),
    package_estimated_date date,
    package_price double precision,
    package_shipping_date date,
    package_status character varying(50) NOT NULL,
    package_tracking_number bigint NOT NULL,
    package_type character varying(50) NOT NULL,
    package_weight double precision NOT NULL,
    branch_id bigint,
    customer_id integer NOT NULL,
    employee_id bigint,
    service_id bigint NOT NULL,
    vehicle_id bigint
);


ALTER TABLE public.package OWNER TO postgres;

--
-- TOC entry 231 (class 1259 OID 17688)
-- Name: payment; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.payment (
    payment_id integer NOT NULL,
    base_amount double precision NOT NULL,
    discount_amount double precision NOT NULL,
    payment_date date,
    payment_method character varying(50),
    payment_status character varying(50) NOT NULL,
    total_amount double precision,
    customer_id integer NOT NULL,
    employee_id bigint NOT NULL,
    package_id integer
);


ALTER TABLE public.payment OWNER TO postgres;

--
-- TOC entry 232 (class 1259 OID 17699)
-- Name: service; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.service (
    service_id bigint NOT NULL,
    category character varying(50) NOT NULL,
    delivery_speed character varying(50),
    description character varying(500),
    insurance_included boolean NOT NULL,
    service_name character varying(100) NOT NULL
);


ALTER TABLE public.service OWNER TO postgres;

--
-- TOC entry 236 (class 1259 OID 17924)
-- Name: service_summary; Type: MATERIALIZED VIEW; Schema: public; Owner: postgres
--

CREATE MATERIALIZED VIEW public.service_summary AS
 SELECT service.service_name,
    count(package.package_id) AS total_packages,
    sum(package.package_price) AS total_price
   FROM (public.service
     JOIN public.package ON ((package.service_id = service.service_id)))
  GROUP BY service.service_name
  ORDER BY (sum(package.package_price)) DESC
  WITH NO DATA;


ALTER MATERIALIZED VIEW public.service_summary OWNER TO postgres;

--
-- TOC entry 233 (class 1259 OID 17710)
-- Name: tracking_event; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tracking_event (
    event_id bigint NOT NULL,
    end_time time(6) without time zone,
    event_date date,
    event_status character varying(20) NOT NULL,
    location character varying(50) NOT NULL,
    notes character varying(400),
    start_time time(6) without time zone,
    branch_id bigint,
    employee_id bigint,
    package_id integer
);


ALTER TABLE public.tracking_event OWNER TO postgres;

--
-- TOC entry 234 (class 1259 OID 17718)
-- Name: vehicle; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.vehicle (
    vehicle_id bigint NOT NULL,
    capacity_weight double precision,
    plate_number character varying(100) NOT NULL,
    vehicle_model character varying(50) NOT NULL,
    vehicle_status character varying(500) NOT NULL,
    vehicle_type character varying(50) NOT NULL,
    branch_id bigint,
    employee_id bigint
);


ALTER TABLE public.vehicle OWNER TO postgres;

--
-- TOC entry 4916 (class 2604 OID 17618)
-- Name: branch_phone id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch_phone ALTER COLUMN id SET DEFAULT nextval('public.branch_phone_id_seq'::regclass);


--
-- TOC entry 4917 (class 2604 OID 17651)
-- Name: employee_phone id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employee_phone ALTER COLUMN id SET DEFAULT nextval('public.employee_phone_id_seq'::regclass);


--
-- TOC entry 4918 (class 2604 OID 17672)
-- Name: offered_at id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.offered_at ALTER COLUMN id SET DEFAULT nextval('public.offered_at_id_seq'::regclass);


--
-- TOC entry 4925 (class 2606 OID 17622)
-- Name: branch_phone branch_phone_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch_phone
    ADD CONSTRAINT branch_phone_pkey PRIMARY KEY (id);


--
-- TOC entry 4920 (class 2606 OID 17613)
-- Name: branch branch_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch
    ADD CONSTRAINT branch_pkey PRIMARY KEY (branch_id);


--
-- TOC entry 4929 (class 2606 OID 17635)
-- Name: customer customer_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.customer
    ADD CONSTRAINT customer_pkey PRIMARY KEY (customer_id);


--
-- TOC entry 4936 (class 2606 OID 17646)
-- Name: departments departments_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.departments
    ADD CONSTRAINT departments_pkey PRIMARY KEY (department_id);


--
-- TOC entry 4938 (class 2606 OID 17655)
-- Name: employee_phone employee_phone_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employee_phone
    ADD CONSTRAINT employee_phone_pkey PRIMARY KEY (id);


--
-- TOC entry 4942 (class 2606 OID 17667)
-- Name: employees employees_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT employees_pkey PRIMARY KEY (employee_id);


--
-- TOC entry 4954 (class 2606 OID 17675)
-- Name: offered_at offered_at_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.offered_at
    ADD CONSTRAINT offered_at_pkey PRIMARY KEY (id);


--
-- TOC entry 4963 (class 2606 OID 17687)
-- Name: package package_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT package_pkey PRIMARY KEY (package_id);


--
-- TOC entry 4969 (class 2606 OID 17698)
-- Name: payment payment_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payment
    ADD CONSTRAINT payment_pkey PRIMARY KEY (payment_id);


--
-- TOC entry 4973 (class 2606 OID 17709)
-- Name: service service_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.service
    ADD CONSTRAINT service_pkey PRIMARY KEY (service_id);


--
-- TOC entry 4978 (class 2606 OID 17717)
-- Name: tracking_event tracking_event_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tracking_event
    ADD CONSTRAINT tracking_event_pkey PRIMARY KEY (event_id);


--
-- TOC entry 4965 (class 2606 OID 17760)
-- Name: package uk_6v5gh7elgxluv9k7rx6xcn6hn; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT uk_6v5gh7elgxluv9k7rx6xcn6hn UNIQUE (package_tracking_number);


--
-- TOC entry 4982 (class 2606 OID 17771)
-- Name: vehicle uk_avfc6x9pcl38sop7lqocxppbb; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vehicle
    ADD CONSTRAINT uk_avfc6x9pcl38sop7lqocxppbb UNIQUE (plate_number);


--
-- TOC entry 4931 (class 2606 OID 17736)
-- Name: customer uk_dwk6cx0afu8bs9o4t536v1j5v; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.customer
    ADD CONSTRAINT uk_dwk6cx0afu8bs9o4t536v1j5v UNIQUE (email);


--
-- TOC entry 4946 (class 2606 OID 17745)
-- Name: employees uk_j9xgmd0ya5jmus09o0b8pqrpb; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT uk_j9xgmd0ya5jmus09o0b8pqrpb UNIQUE (email);


--
-- TOC entry 4923 (class 2606 OID 17732)
-- Name: branch uk_l1pmlbgg6hdjwb9mb4mddnwbt; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch
    ADD CONSTRAINT uk_l1pmlbgg6hdjwb9mb4mddnwbt UNIQUE (manager_id);


--
-- TOC entry 4984 (class 2606 OID 17773)
-- Name: vehicle uk_li3e69guab2sbby0mrqoh40bm; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vehicle
    ADD CONSTRAINT uk_li3e69guab2sbby0mrqoh40bm UNIQUE (employee_id);


--
-- TOC entry 4948 (class 2606 OID 17749)
-- Name: employees uk_m8m2ojghndwowq4wpdsp4743v; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT uk_m8m2ojghndwowq4wpdsp4743v UNIQUE (national_id);


--
-- TOC entry 4971 (class 2606 OID 17764)
-- Name: payment uk_mnde3de2gi26tx1igkn81ch2f; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payment
    ADD CONSTRAINT uk_mnde3de2gi26tx1igkn81ch2f UNIQUE (package_id);


--
-- TOC entry 4950 (class 2606 OID 17751)
-- Name: employees uk_ntm3dnhp9fnjlrb1a5llqkxu3; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT uk_ntm3dnhp9fnjlrb1a5llqkxu3 UNIQUE (vehicle_id);


--
-- TOC entry 4952 (class 2606 OID 17747)
-- Name: employees uk_qc7t6xrop0ftgouxnmhje9rrw; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT uk_qc7t6xrop0ftgouxnmhje9rrw UNIQUE (license_number);


--
-- TOC entry 4956 (class 2606 OID 17753)
-- Name: offered_at ukd8ap4kgcdrx0ge8i8gcsyswcm; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.offered_at
    ADD CONSTRAINT ukd8ap4kgcdrx0ge8i8gcsyswcm UNIQUE (service_id, branch_id);


--
-- TOC entry 4934 (class 2606 OID 17739)
-- Name: customer_phone uke8eibmhlg4k7199bddfr2kuse; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.customer_phone
    ADD CONSTRAINT uke8eibmhlg4k7199bddfr2kuse UNIQUE (customer_id, phone_number);


--
-- TOC entry 4940 (class 2606 OID 17741)
-- Name: employee_phone ukg6jtapl9j0ojemxiuh6jvpfco; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employee_phone
    ADD CONSTRAINT ukg6jtapl9j0ojemxiuh6jvpfco UNIQUE (employee_id, employee_phone);


--
-- TOC entry 4927 (class 2606 OID 17734)
-- Name: branch_phone uktac67kwmt3v1higqcn9gn474j; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch_phone
    ADD CONSTRAINT uktac67kwmt3v1higqcn9gn474j UNIQUE (branch_id, branch_phone);


--
-- TOC entry 4986 (class 2606 OID 17729)
-- Name: vehicle vehicle_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vehicle
    ADD CONSTRAINT vehicle_pkey PRIMARY KEY (vehicle_id);


--
-- TOC entry 4921 (class 1259 OID 17730)
-- Name: idx_branch_employee; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_branch_employee ON public.branch USING btree (manager_id);


--
-- TOC entry 4932 (class 1259 OID 17737)
-- Name: idx_customer_phone_customer; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_customer_phone_customer ON public.customer_phone USING btree (customer_id);


--
-- TOC entry 4943 (class 1259 OID 17743)
-- Name: idx_employee_branch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_employee_branch ON public.employees USING btree (branch_id);


--
-- TOC entry 4944 (class 1259 OID 17742)
-- Name: idx_employee_department; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_employee_department ON public.employees USING btree (department_id);


--
-- TOC entry 4957 (class 1259 OID 17756)
-- Name: idx_package_branch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_package_branch ON public.package USING btree (branch_id);


--
-- TOC entry 4958 (class 1259 OID 17758)
-- Name: idx_package_customer; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_package_customer ON public.package USING btree (customer_id);


--
-- TOC entry 4959 (class 1259 OID 17754)
-- Name: idx_package_employee; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_package_employee ON public.package USING btree (employee_id);


--
-- TOC entry 4960 (class 1259 OID 17757)
-- Name: idx_package_service; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_package_service ON public.package USING btree (service_id);


--
-- TOC entry 4961 (class 1259 OID 17755)
-- Name: idx_package_vehicle; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_package_vehicle ON public.package USING btree (vehicle_id);


--
-- TOC entry 4966 (class 1259 OID 17761)
-- Name: idx_payment_employee; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_payment_employee ON public.payment USING btree (employee_id);


--
-- TOC entry 4967 (class 1259 OID 17762)
-- Name: idx_payment_package; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_payment_package ON public.payment USING btree (package_id);


--
-- TOC entry 4974 (class 1259 OID 17766)
-- Name: idx_tracking_event_branch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_tracking_event_branch ON public.tracking_event USING btree (branch_id);


--
-- TOC entry 4975 (class 1259 OID 17765)
-- Name: idx_tracking_event_employee; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_tracking_event_employee ON public.tracking_event USING btree (employee_id);


--
-- TOC entry 4976 (class 1259 OID 17767)
-- Name: idx_tracking_event_package; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_tracking_event_package ON public.tracking_event USING btree (package_id);


--
-- TOC entry 4979 (class 1259 OID 17769)
-- Name: idx_vehicle_branch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_vehicle_branch ON public.vehicle USING btree (branch_id);


--
-- TOC entry 4980 (class 1259 OID 17768)
-- Name: idx_vehicle_employee; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_vehicle_employee ON public.vehicle USING btree (employee_id);


--
-- TOC entry 4988 (class 2606 OID 17779)
-- Name: branch_phone fk1251yi6cgbaehdb35mjy6hmg8; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch_phone
    ADD CONSTRAINT fk1251yi6cgbaehdb35mjy6hmg8 FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 4993 (class 2606 OID 17819)
-- Name: employees fk12qhbyd7uqgq2lq4m3egvox54; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT fk12qhbyd7uqgq2lq4m3egvox54 FOREIGN KEY (vehicle_id) REFERENCES public.vehicle(vehicle_id);


--
-- TOC entry 4994 (class 2606 OID 17809)
-- Name: employees fk2q9drrvhye5m5ivk5h6re2b4i; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT fk2q9drrvhye5m5ivk5h6re2b4i FOREIGN KEY (supervisor_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4990 (class 2606 OID 17789)
-- Name: departments fk56q3esufky8u69xbmo4n63c4r; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.departments
    ADD CONSTRAINT fk56q3esufky8u69xbmo4n63c4r FOREIGN KEY (manager_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4995 (class 2606 OID 17814)
-- Name: employees fk5h7ltiai76codxgg6nqugcqod; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT fk5h7ltiai76codxgg6nqugcqod FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 5007 (class 2606 OID 17879)
-- Name: tracking_event fk5luam0fl9xi81fvb7cjw4nt6f; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tracking_event
    ADD CONSTRAINT fk5luam0fl9xi81fvb7cjw4nt6f FOREIGN KEY (employee_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4999 (class 2606 OID 17834)
-- Name: package fk63hryoc2txaewpqamy1kc1neu; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT fk63hryoc2txaewpqamy1kc1neu FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 5000 (class 2606 OID 17844)
-- Name: package fk9gevaj06j31thspsrd7ah4bkv; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT fk9gevaj06j31thspsrd7ah4bkv FOREIGN KEY (employee_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 5010 (class 2606 OID 17889)
-- Name: vehicle fk_vehicle_branch; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vehicle
    ADD CONSTRAINT fk_vehicle_branch FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 5011 (class 2606 OID 17894)
-- Name: vehicle fk_vehicle_employee; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vehicle
    ADD CONSTRAINT fk_vehicle_employee FOREIGN KEY (employee_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4991 (class 2606 OID 17794)
-- Name: departments fka3lylktemui6i797v41w02mgj; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.departments
    ADD CONSTRAINT fka3lylktemui6i797v41w02mgj FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 5001 (class 2606 OID 17849)
-- Name: package fka7s79bpk3qm44qt0eb37aeu9p; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT fka7s79bpk3qm44qt0eb37aeu9p FOREIGN KEY (service_id) REFERENCES public.service(service_id);


--
-- TOC entry 5002 (class 2606 OID 17839)
-- Name: package fkbxdgtyx3jtwsjyvvm8uov1nka; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT fkbxdgtyx3jtwsjyvvm8uov1nka FOREIGN KEY (customer_id) REFERENCES public.customer(customer_id);


--
-- TOC entry 5004 (class 2606 OID 17859)
-- Name: payment fkby2skjf3ov608yb6nm16b49lg; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payment
    ADD CONSTRAINT fkby2skjf3ov608yb6nm16b49lg FOREIGN KEY (customer_id) REFERENCES public.customer(customer_id);


--
-- TOC entry 5005 (class 2606 OID 17869)
-- Name: payment fkca4asx299fmcrr0o45j40cglq; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payment
    ADD CONSTRAINT fkca4asx299fmcrr0o45j40cglq FOREIGN KEY (package_id) REFERENCES public.package(package_id);


--
-- TOC entry 4987 (class 2606 OID 17774)
-- Name: branch fkcaso629pnpqpxrp9o4n14o47; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.branch
    ADD CONSTRAINT fkcaso629pnpqpxrp9o4n14o47 FOREIGN KEY (manager_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4992 (class 2606 OID 17799)
-- Name: employee_phone fkfwqci2jho6164e9mg2k6iuow8; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employee_phone
    ADD CONSTRAINT fkfwqci2jho6164e9mg2k6iuow8 FOREIGN KEY (employee_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 4996 (class 2606 OID 17804)
-- Name: employees fkgy4qe3dnqrm3ktd76sxp7n4c2; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.employees
    ADD CONSTRAINT fkgy4qe3dnqrm3ktd76sxp7n4c2 FOREIGN KEY (department_id) REFERENCES public.departments(department_id);


--
-- TOC entry 5008 (class 2606 OID 17884)
-- Name: tracking_event fkhe6ehudljqxt1ijuj1j4mv3qu; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tracking_event
    ADD CONSTRAINT fkhe6ehudljqxt1ijuj1j4mv3qu FOREIGN KEY (package_id) REFERENCES public.package(package_id);


--
-- TOC entry 5006 (class 2606 OID 17864)
-- Name: payment fkhg50rlq0e4i257ky15tgdn5dw; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payment
    ADD CONSTRAINT fkhg50rlq0e4i257ky15tgdn5dw FOREIGN KEY (employee_id) REFERENCES public.employees(employee_id);


--
-- TOC entry 5003 (class 2606 OID 17854)
-- Name: package fkklqge4gvhgeja5ofislq408u4; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.package
    ADD CONSTRAINT fkklqge4gvhgeja5ofislq408u4 FOREIGN KEY (vehicle_id) REFERENCES public.vehicle(vehicle_id);


--
-- TOC entry 5009 (class 2606 OID 17874)
-- Name: tracking_event fkleu9s5888o3dubvb9346qoseo; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tracking_event
    ADD CONSTRAINT fkleu9s5888o3dubvb9346qoseo FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 4989 (class 2606 OID 17784)
-- Name: customer_phone fkni7c19gxj6a4t4eu60khpbi9u; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.customer_phone
    ADD CONSTRAINT fkni7c19gxj6a4t4eu60khpbi9u FOREIGN KEY (customer_id) REFERENCES public.customer(customer_id);


--
-- TOC entry 4997 (class 2606 OID 17829)
-- Name: offered_at fkpw5co9eji6dhs5o8hq8ag5844; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.offered_at
    ADD CONSTRAINT fkpw5co9eji6dhs5o8hq8ag5844 FOREIGN KEY (service_id) REFERENCES public.service(service_id);


--
-- TOC entry 4998 (class 2606 OID 17824)
-- Name: offered_at fkscntbp9hiuelg5ltr08yesnkf; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.offered_at
    ADD CONSTRAINT fkscntbp9hiuelg5ltr08yesnkf FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


-- Completed on 2026-12-11 10:38:22

--
-- PostgreSQL database dump complete
--

\unrestrict g3RV5d886wPzUZviUQCxYaaosqC3hvj4kEOZhT4GFd8KAAynwUCJJ3RQiFmGyRi

