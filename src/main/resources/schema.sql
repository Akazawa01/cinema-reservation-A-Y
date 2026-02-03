DROP TABLE IF EXISTS notification_log CASCADE;
DROP TABLE IF EXISTS concession_order CASCADE;
DROP TABLE IF EXISTS booking_seat CASCADE;
DROP TABLE IF EXISTS booking CASCADE;
DROP TABLE IF EXISTS seat CASCADE;
DROP TABLE IF EXISTS screening CASCADE;
DROP TABLE IF EXISTS movie_tag CASCADE;
DROP TABLE IF EXISTS movie CASCADE;
DROP TABLE IF EXISTS staff_shift CASCADE;
DROP TABLE IF EXISTS reservation CASCADE;
DROP TABLE IF EXISTS app_user CASCADE;

-- app_user
CREATE TABLE app_user (
    id SERIAL PRIMARY KEY,
    email VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(80) NOT NULL,
    role VARCHAR(20) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- movie
CREATE TABLE movie (
    id SERIAL PRIMARY KEY,
    title VARCHAR(160) NOT NULL,
    description TEXT,
    duration_minutes INT,
    rating VARCHAR(10),
    trailer_url VARCHAR(255),
    status VARCHAR(20) NOT NULL,
    release_date DATE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    image_url VARCHAR(500)
);

CREATE TABLE movie_tag (
    movie_id INT NOT NULL REFERENCES movie(id),
    tag VARCHAR(50) NOT NULL
);

-- screening
CREATE TABLE screening (
    id SERIAL PRIMARY KEY,
    movie_id INT NOT NULL REFERENCES movie(id),
    screen_name VARCHAR(40) NOT NULL,
    start_at TIMESTAMPTZ NOT NULL,
    end_at TIMESTAMPTZ NOT NULL,
    status VARCHAR(20) NOT NULL,
    base_price NUMERIC(10,2) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- seat
CREATE TABLE seat (
    id SERIAL PRIMARY KEY,
    screen_name VARCHAR(40) NOT NULL,
    row_label VARCHAR(5) NOT NULL,
    seat_number INT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

-- booking
CREATE TABLE booking (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES app_user(id),
    screening_id INT NOT NULL REFERENCES screening(id),
    total_price NUMERIC(12,2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    qr_code_data VARCHAR(512),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- booking_seat
CREATE TABLE booking_seat (
    id SERIAL PRIMARY KEY,
    booking_id INT NOT NULL REFERENCES booking(id),
    seat_id INT NOT NULL REFERENCES seat(id),
    price NUMERIC(10,2) NOT NULL
);

-- concession_order
CREATE TABLE concession_order (
    id SERIAL PRIMARY KEY,
    booking_id INT NOT NULL REFERENCES booking(id),
    item_name VARCHAR(120) NOT NULL,
    quantity INT NOT NULL,
    unit_price NUMERIC(10,2) NOT NULL
);

-- staff_shift
CREATE TABLE staff_shift (
    id SERIAL PRIMARY KEY,
    staff_id INT NOT NULL REFERENCES app_user(id),
    date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- notification_log
CREATE TABLE notification_log (
    id SERIAL PRIMARY KEY,
    booking_id INT REFERENCES booking(id),
    channel VARCHAR(20) NOT NULL,
    status VARCHAR(50) NOT NULL,
    payload TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- reservation
CREATE TABLE reservation (
    id SERIAL PRIMARY KEY,
    staff_id INT NOT NULL REFERENCES app_user(id),
    date DATE NOT NULL,
    time_slot VARCHAR(20) NOT NULL,
    menu VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
