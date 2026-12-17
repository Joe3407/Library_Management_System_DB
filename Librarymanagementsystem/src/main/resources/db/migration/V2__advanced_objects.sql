-- VIEW 
CREATE OR REPLACE VIEW book_full_details AS
SELECT 
    b.title, 
    b.year, 
    b.isbn, 
    p.name AS publisher_name, 
    a.first_name || ' ' || a.last_name AS author_full_name
FROM book b
INNER JOIN publisher p ON b.publisher_id = p.publisher_id
INNER JOIN writes w ON b.book_id = w.book_id
INNER JOIN author a ON w.author_id = a.author_id;

-- MATERIALIZED VIEW 
DROP MATERIALIZED VIEW IF EXISTS publisher_performance_stats;
CREATE MATERIALIZED VIEW publisher_performance_stats AS
SELECT 
    p.name AS publisher_name,
    COUNT(DISTINCT b.book_id) AS total_books_published,
    AVG(b.year) AS average_publication_year,
    MIN(b.year) AS oldest_book_year,
    MAX(b.year) AS newest_book_year,
    COUNT(br.book_id) AS total_borrows
FROM publisher p
LEFT JOIN book b ON p.publisher_id = b.publisher_id
LEFT JOIN borrows br ON b.book_id = br.book_id
GROUP BY p.name;

-- FUNCTION 
CREATE OR REPLACE FUNCTION get_borrow_count(p_title VARCHAR(100))
RETURNS INTEGER 
LANGUAGE plpgsql
AS $$
DECLARE
    v_count INTEGER;
BEGIN
    SELECT COUNT(id) INTO v_count
    FROM borrows 
    WHERE book_id = (SELECT book_id 
                     FROM book 
                     WHERE title = p_title);

    RETURN v_count;
END;
$$;

-- STORED PROCEDURE
CREATE OR REPLACE PROCEDURE update_reader_status(p_reader_id INTEGER, p_new_status VARCHAR(50))
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE reader 
    SET status = p_new_status 
    WHERE reader_id = p_reader_id;

    RAISE NOTICE 'Status for Reader % has been updated to %', p_reader_id, p_new_status;
END;
$$;

-- INDEX 
DROP INDEX IF EXISTS idx_book_title;
CREATE INDEX idx_book_title ON book (title);