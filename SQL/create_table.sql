CREATE TABLE Students (
	id serial PRIMARY KEY,
	name VARCHAR(50) NOT NULL,
	age INT CHECK ( age > 0 ),
	email VARCHAR(50) UNIQUE,
	phone VARCHAR(20)
);
