--Create Table
CREATE TABLE articles (
                          id SERIAL PRIMARY KEY,
                          title VARCHAR(100),
                          description TEXT,
                          author VARCHAR(50),
                          is_published BOOLEAN,
                          view_count INT
);

-- Insert 10 IT lessons
INSERT INTO articles (title, description, author, is_published, view_count)
VALUES
    ('Java Programming', 'Learn Java from basics to advanced', 'Instructor A', false, 100),
    ('Web Development', 'HTML, CSS, JavaScript, React', 'Instructor B', true, 90),
    ('Data Structures', 'Learn arrays, linked lists, stacks, queues', 'Instructor C', true, 80),
    ('Algorithms', 'Sorting, searching, dynamic programming', 'Instructor D', false, 70),
    ('Database Systems', 'SQL, PostgreSQL, MySQL basics', 'Instructor E', false, 60),
    ('Network Security', 'Basics of cybersecurity and network protection', 'Instructor F', true, 50),
    ('Operating Systems', 'Learn OS concepts and processes', 'Instructor G', true, 40),
    ('Software Engineering', 'Development methodologies and tools', 'Instructor H', false, 30),
    ('Machine Learning', 'Intro to AI and ML algorithms', 'Instructor I', true, 20),
    ('Cloud Computing', 'AWS, Azure, Google Cloud basics', 'Instructor J', false, 10);

-- Update 3 lessons author to ISTAD
UPDATE articles
SET author = 'ISTAD'
WHERE id IN (2, 3);  -- Use explicit IDs to avoid LIMIT issues

-- Update 2 lessons as unpublished
UPDATE articles
SET is_published = false
WHERE id IN (5, 2);  -- Explicit IDs

-- Delete 1 lesson where unpublished and lowest view_count
DELETE FROM articles
WHERE is_published = false
AND view_count = ( SELECT MIN (is_published)
                   FROM articles
                   WHERE is_published = false);

-- Select all to display in columns
SELECT * FROM articles




