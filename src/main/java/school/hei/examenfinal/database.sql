DROP TABLE IF EXISTS donation;
DROP TABLE IF EXISTS expense;
DROP TABLE IF EXISTS cashflow;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id VARCHAR(50) PRIMARY KEY,
                       ref VARCHAR(50) NOT NULL UNIQUE,
                       first_name VARCHAR(100) NOT NULL,
                       last_name VARCHAR(100) NOT NULL,
                       email VARCHAR(150) NOT NULL UNIQUE,
                       phone VARCHAR(30)
);

CREATE TABLE cashflow (
                          id VARCHAR(50) PRIMARY KEY,
                          created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                          amount NUMERIC(15, 2) NOT NULL,
                          user_id VARCHAR(50) NOT NULL,

                          CONSTRAINT fk_cashflow_user
                              FOREIGN KEY (user_id)
                                  REFERENCES users(id)
);

CREATE TABLE donation (
                          id VARCHAR(50) PRIMARY KEY,
                          comment VARCHAR(255),

                          CONSTRAINT fk_donation_cashflow
                              FOREIGN KEY (id)
                                  REFERENCES cashflow(id)
                                  ON DELETE CASCADE
);

CREATE TABLE expense (
                         id VARCHAR(50) PRIMARY KEY,
                         reason VARCHAR(255) NOT NULL,
                         frequency VARCHAR(20) NOT NULL,

                         CONSTRAINT fk_expense_cashflow
                             FOREIGN KEY (id)
                                 REFERENCES cashflow(id)
                                 ON DELETE CASCADE,

                         CONSTRAINT check_expense_frequency
                             CHECK (frequency IN ('NONE', 'MONTHLY', 'WEEKLY', 'YEARLY'))
);