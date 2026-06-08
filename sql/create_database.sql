-- ============================================================
-- Central Library OPAC — Full Database Setup
-- Run:  source /path/to/create_database.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

DROP TABLE IF EXISTS books;

CREATE TABLE books (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    title        VARCHAR(255)  NOT NULL,
    author       VARCHAR(255)  NOT NULL,
    isbn         VARCHAR(20),
    publisher    VARCHAR(255),
    edition      VARCHAR(50),
    category     VARCHAR(100),
    description  TEXT,
    cover_image  VARCHAR(500)  DEFAULT 'images/covers/default.svg',
    available    INT           DEFAULT 0
);

-- ============================================================
-- Sample Books (39 titles)
-- ============================================================

INSERT INTO books (title, author, isbn, publisher, edition, category, description, cover_image, available) VALUES

-- Programming
('Java Programming', 'Balagurusamy', '9789351343200', 'McGraw Hill Education', '5th Edition', 'Programming',
 'A comprehensive introduction to Java programming covering fundamentals, OOP concepts, exception handling, multithreading, and practical examples for beginners and intermediate learners.',
 'images/covers/default.svg', 15),

('Core Java Volume I', 'Cay Horstmann', '9780135166307', 'Pearson', '11th Edition', 'Programming',
 'An in-depth guide to the Java SE platform covering core language features, collections, concurrency, and modern Java APIs with detailed examples.',
 'images/covers/default.svg', 12),

('Effective Java', 'Joshua Bloch', '9780134685991', 'Addison-Wesley', '3rd Edition', 'Programming',
 'Best practices and idioms for writing clear, correct, and efficient Java code. Essential reading for professional Java developers.',
 'images/covers/default.svg', 8),

('Programming in C', 'E. Balagurusamy', '9780070616865', 'McGraw Hill Education', '4th Edition', 'Programming',
 'A structured approach to C programming with emphasis on problem-solving, pointers, structures, and file handling for engineering students.',
 'images/covers/default.svg', 18),

('Let Us C', 'Yashwant Kanetkar', '9788183331630', 'BPB Publications', '17th Edition', 'Programming',
 'One of the most popular C programming books in India, covering basics to advanced topics with numerous solved examples and exercises.',
 'images/covers/default.svg', 10),

-- Data Structures
('Data Structures', 'Horowitz', '9788173716058', 'Universities Press', '2nd Edition', 'Data Structures',
 'Fundamental data structures including arrays, linked lists, stacks, queues, trees, and graphs with algorithm analysis and implementation in multiple languages.',
 'images/covers/default.svg', 11),

('Data Structures Using C', 'Reema Thareja', '9780198099305', 'Oxford University Press', '2nd Edition', 'Data Structures',
 'Practical implementation of data structures in C with step-by-step explanations, memory diagrams, and programming exercises.',
 'images/covers/default.svg', 9),

('Algorithms', 'Robert Sedgewick', '9780321573513', 'Addison-Wesley', '4th Edition', 'Data Structures',
 'A comprehensive treatment of algorithms and data structures with Java implementations, covering sorting, searching, graph algorithms, and string processing.',
 'images/covers/default.svg', 7),

-- Database
('Database Systems', 'Korth', '9789332901384', 'McGraw Hill Education', '6th Edition', 'Database',
 'Covers relational database design, SQL, normalization, transaction management, and query optimization — a standard textbook for DBMS courses.',
 'images/covers/default.svg', 13),

('Database Management Systems', 'Raghu Ramakrishnan', '9780072465638', 'McGraw Hill Education', '3rd Edition', 'Database',
 'Introduces database concepts from first principles through storage, indexing, query processing, and application development with real-world examples.',
 'images/covers/default.svg', 6),

('SQL Fundamentals', 'John Patrick', '9780131407336', 'Prentice Hall', '3rd Edition', 'Database',
 'A hands-on guide to SQL for querying, inserting, updating, and managing relational databases with practical business scenarios.',
 'images/covers/default.svg', 10),

-- Networking
('Computer Networks', 'Tanenbaum', '9789332518742', 'Pearson', '5th Edition', 'Networking',
 'Classic textbook on computer networking covering the physical layer through application layer, protocols, and network security fundamentals.',
 'images/covers/default.svg', 14),

('Data Communications and Networking', 'Behrouz Forouzan', '9780073376223', 'McGraw Hill Education', '5th Edition', 'Networking',
 'Explores data communication principles, network models, transmission media, and internetworking with clear diagrams and examples.',
 'images/covers/default.svg', 8),

('TCP/IP Illustrated', 'W. Richard Stevens', '9780201633465', 'Addison-Wesley', '1st Edition', 'Networking',
 'Definitive guide to the TCP/IP protocol suite with detailed packet-level analysis and implementation insights from a networking expert.',
 'images/covers/default.svg', 4),

-- Operating Systems
('Operating Systems', 'Galvin', '9788126554274', 'Wiley', '9th Edition', 'Operating Systems',
 'Covers process management, memory management, file systems, and I/O with case studies of Windows, Linux, and other modern operating systems.',
 'images/covers/default.svg', 16),

('Modern Operating Systems', 'Tanenbaum', '9780133591620', 'Pearson', '4th Edition', 'Operating Systems',
 'Examines the design and implementation of modern OS internals including processes, threads, memory, and distributed systems.',
 'images/covers/default.svg', 9),

('Operating System Concepts', 'Silberschatz', '9781119800366', 'Wiley', '10th Edition', 'Operating Systems',
 'The dinosaur book — comprehensive coverage of OS principles with programming projects and real-world case studies.',
 'images/covers/default.svg', 10),

-- Software Engineering
('Software Engineering', 'Ian Sommerville', '9789332582699', 'Pearson', '10th Edition', 'Software Engineering',
 'Covers the full software development lifecycle including requirements, design, testing, deployment, and agile methodologies.',
 'images/covers/default.svg', 12),

('Software Engineering Practitioner', 'Roger Pressman', '9780078022125', 'McGraw Hill Education', '8th Edition', 'Software Engineering',
 'Practical approach to software engineering with emphasis on project management, quality assurance, and modern development practices.',
 'images/covers/default.svg', 7),

-- Web Development
('Learning HTML and CSS', 'Jon Duckett', '9781118008188', 'Wiley', '1st Edition', 'Web Development',
 'A beautifully designed visual guide to building web pages with HTML5 and CSS3, ideal for beginners learning front-end development.',
 'images/covers/default.svg', 15),

('JavaScript The Good Parts', 'Douglas Crockford', '9780596517748', 'O''Reilly Media', '1st Edition', 'Web Development',
 'Identifies the elegant and reliable features of JavaScript while warning about the bad parts — essential for writing quality JS code.',
 'images/covers/default.svg', 9),

('Node.js Design Patterns', 'Mario Casciaro', '9781839214110', 'Packt Publishing', '2nd Edition', 'Web Development',
 'Explores design patterns and best practices for building scalable, maintainable server-side applications with Node.js.',
 'images/covers/default.svg', 5),

-- Artificial Intelligence
('Artificial Intelligence', 'Stuart Russell', '9780136042594', 'Pearson', '3rd Edition', 'Artificial Intelligence',
 'The leading AI textbook covering search, knowledge representation, machine learning, natural language processing, and robotics.',
 'images/covers/default.svg', 6),

('Deep Learning', 'Ian Goodfellow', '9780262035613', 'MIT Press', '1st Edition', 'Artificial Intelligence',
 'Comprehensive reference on deep learning covering neural networks, optimization, CNNs, RNNs, and practical applications in industry.',
 'images/covers/default.svg', 4),

('Machine Learning', 'Tom Mitchell', '9780070428072', 'McGraw Hill Education', '1st Edition', 'Artificial Intelligence',
 'Foundational text on machine learning algorithms including decision trees, neural networks, Bayesian learning, and reinforcement learning.',
 'images/covers/default.svg', 5),

-- Mathematics
('Engineering Mathematics', 'B.S. Grewal', '9789352832161', 'Khanna Publishers', '44th Edition', 'Mathematics',
 'Standard engineering mathematics reference covering calculus, linear algebra, differential equations, and complex analysis with solved problems.',
 'images/covers/default.svg', 20),

('Higher Engineering Mathematics', 'Kreyszig', '9780470458363', 'Wiley', '10th Edition', 'Mathematics',
 'Advanced engineering mathematics text covering vector calculus, Fourier analysis, partial differential equations, and numerical methods.',
 'images/covers/default.svg', 12),

('Discrete Mathematics', 'Kenneth Rosen', '9780073383092', 'McGraw Hill Education', '7th Edition', 'Mathematics',
 'Covers logic, sets, combinatorics, graph theory, and number theory — essential mathematical foundations for computer science students.',
 'images/covers/default.svg', 11),

-- Physics
('Engineering Physics', 'R.K. Gaur', '9788189928827', 'Dhanpat Rai Publications', '2nd Edition', 'Physics',
 'Engineering physics textbook covering mechanics, thermodynamics, optics, and modern physics tailored for first-year engineering students.',
 'images/covers/default.svg', 14),

('Concepts of Physics', 'H.C. Verma', '9788177091878', 'Bharati Bhawan', '2nd Edition', 'Physics',
 'Highly regarded physics book for competitive exam preparation with conceptual problems and clear explanations of physical principles.',
 'images/covers/default.svg', 18),

-- Blockchain
('Mastering Blockchain', 'Imran Bashir', '9781839213199', 'Packt Publishing', '3rd Edition', 'Blockchain',
 'Complete guide to blockchain technology covering Bitcoin, Ethereum, smart contracts, consensus algorithms, and decentralized applications.',
 'images/covers/default.svg', 5),

('Blockchain Basics', 'Daniel Drescher', '9781484226032', 'Apress', '1st Edition', 'Blockchain',
 'Non-technical introduction to blockchain concepts explaining how distributed ledgers work without requiring programming knowledge.',
 'images/covers/default.svg', 7),

('Mastering Ethereum', 'Andreas Antonopoulos', '9781491971949', 'O''Reilly Media', '1st Edition', 'Blockchain',
 'In-depth guide to Ethereum platform covering smart contract development, DApps, tokens, and the Ethereum Virtual Machine.',
 'images/covers/default.svg', 4),

-- Cyber Security
('Computer Security', 'William Stallings', '9780133773926', 'Pearson', '1st Edition', 'Cyber Security',
 'Comprehensive overview of computer and network security including cryptography, authentication, access control, and security management.',
 'images/covers/default.svg', 8),

('Cryptography and Network Security', 'William Stallings', '9789352869174', 'Pearson', '7th Edition', 'Cyber Security',
 'Covers symmetric and asymmetric cryptography, digital signatures, network security protocols, and wireless security in detail.',
 'images/covers/default.svg', 10),

-- Competitive Programming
('Competitive Programming', 'Steven Halim', '9783319725465', 'Springer', '4th Edition', 'Competitive Programming',
 'Essential algorithms and data structures for programming contests with UVa Online Judge problem references and implementation tips.',
 'images/covers/default.svg', 6),

('CP Handbook', 'Antti Laaksonen', '9783030393189', 'Springer', '1st Edition', 'Competitive Programming',
 'Compact handbook of competitive programming techniques covering dynamic programming, graph algorithms, and mathematical topics.',
 'images/covers/default.svg', 7),

-- General Reference
('Encyclopedia of Computer Science', 'Anthony Ralston', '9780470864126', 'Wiley', '4th Edition', 'General Reference',
 'Authoritative encyclopedia covering the full breadth of computer science from theoretical foundations to applied computing disciplines.',
 'images/covers/default.svg', 3),

('Oxford English Dictionary', 'Oxford Press', '9780199573156', 'Oxford University Press', '2nd Edition', 'General Reference',
 'The definitive record of the English language — an indispensable reference work for academic writing and language research.',
 'images/covers/default.svg', 5);

-- Verify
SELECT COUNT(*) AS total_books FROM books;
SELECT category, COUNT(*) AS count FROM books GROUP BY category ORDER BY category;
