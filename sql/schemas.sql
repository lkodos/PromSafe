DROP TABLE IF EXISTS questions_groups;
DROP TABLE IF EXISTS answers;
DROP TABLE IF EXISTS questions;
DROP TABLE IF EXISTS groups;
DROP TABLE IF EXISTS topics;

CREATE TABLE IF NOT EXISTS groups
(
    id         INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    group_name TEXT UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS topics
(
    id    INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    topic TEXT UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS questions
(
    id       INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    question TEXT UNIQUE NOT NULL,
    topic_id INT         NOT NULL REFERENCES topics (id)
);

CREATE TABLE IF NOT EXISTS answers
(
    id          INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    answer      TEXT NOT NULL,
    is_correct  BOOLEAN,
    question_id INT  NOT NULL REFERENCES questions (id) ON DELETE CASCADE,
    UNIQUE (question_id, answer)
);

CREATE TABLE IF NOT EXISTS questions_groups
(
    question_id INT NOT NULL REFERENCES questions (id),
    group_id    INT NOT NULL REFERENCES groups (id),
    PRIMARY KEY (question_id, group_id)
);