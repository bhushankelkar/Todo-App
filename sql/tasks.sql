CREATE TABLE tasks (
                       id SERIAL PRIMARY KEY,
                       user_id integer references users(id) on delete cascade,
                       title VARCHAR(255) NOT NULL,
                       description TEXT,
                       due_date DATE,
                       completed BOOLEAN NOT NULL,
                       deleted BOOLEAN NOT NULL,
                       created_at DATE NOT NULL,
                       updated_at DATE
);

