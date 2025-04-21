CREATE TABLE questions(
    id SERIAL PRIMARY KEY,
    question TEXT NOT NULL,
    description TEXT NOT NULL,
    image_address TEXT NOT NULL
);

CREATE TABLE answers(
    id SERIAL PRIMARY KEY,
    answer TEXT NOT NULL,
    question_id INT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

CREATE TABLE items(
    name TEXT PRIMARY KEY,
    image_address TEXT NOT NULL,
    bin TEXT NOT NULL,
    info TEXT NOT NULL
);