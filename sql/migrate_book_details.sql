-- ============================================================
-- Central Library OPAC — Migration: Book Details Feature
-- Run on EXISTING library_db that has the old books table.
-- Safe to run once. Skip columns that already exist if re-run.
-- ============================================================

USE library_db;

-- Step 1: Add new columns (ignore errors if columns already exist)
ALTER TABLE books ADD COLUMN publisher   VARCHAR(255)  NULL AFTER isbn;
ALTER TABLE books ADD COLUMN edition     VARCHAR(50)   NULL AFTER publisher;
ALTER TABLE books ADD COLUMN category    VARCHAR(100)  NULL AFTER edition;
ALTER TABLE books ADD COLUMN description TEXT          NULL AFTER category;
ALTER TABLE books ADD COLUMN cover_image VARCHAR(500)  DEFAULT 'images/covers/default.svg' AFTER description;

-- Step 2: Set default cover for rows missing one
UPDATE books SET cover_image = 'images/covers/default.svg' WHERE cover_image IS NULL OR cover_image = '';

-- Step 3: Populate metadata by title
UPDATE books SET publisher='McGraw Hill Education', edition='5th Edition', category='Programming',
  description='A comprehensive introduction to Java programming covering fundamentals, OOP concepts, exception handling, multithreading, and practical examples.'
  WHERE title='Java Programming';

UPDATE books SET publisher='Pearson', edition='11th Edition', category='Programming',
  description='An in-depth guide to the Java SE platform covering core language features, collections, concurrency, and modern Java APIs.'
  WHERE title='Core Java Volume I';

UPDATE books SET publisher='Addison-Wesley', edition='3rd Edition', category='Programming',
  description='Best practices and idioms for writing clear, correct, and efficient Java code.'
  WHERE title='Effective Java';

UPDATE books SET publisher='McGraw Hill Education', edition='4th Edition', category='Programming',
  description='A structured approach to C programming with emphasis on problem-solving, pointers, structures, and file handling.'
  WHERE title='Programming in C';

UPDATE books SET publisher='BPB Publications', edition='17th Edition', category='Programming',
  description='Popular C programming book covering basics to advanced topics with numerous solved examples.'
  WHERE title='Let Us C';

UPDATE books SET publisher='Universities Press', edition='2nd Edition', category='Data Structures',
  description='Fundamental data structures including arrays, linked lists, stacks, queues, trees, and graphs with algorithm analysis.'
  WHERE title='Data Structures';

UPDATE books SET publisher='Oxford University Press', edition='2nd Edition', category='Data Structures',
  description='Practical implementation of data structures in C with step-by-step explanations and programming exercises.'
  WHERE title='Data Structures Using C';

UPDATE books SET publisher='Addison-Wesley', edition='4th Edition', category='Data Structures',
  description='Comprehensive treatment of algorithms and data structures with Java implementations.'
  WHERE title='Algorithms';

UPDATE books SET publisher='McGraw Hill Education', edition='6th Edition', category='Database',
  description='Covers relational database design, SQL, normalization, transaction management, and query optimization.'
  WHERE title='Database Systems';

UPDATE books SET publisher='McGraw Hill Education', edition='3rd Edition', category='Database',
  description='Introduces database concepts from first principles through storage, indexing, and query processing.'
  WHERE title='Database Management Systems';

UPDATE books SET publisher='Prentice Hall', edition='3rd Edition', category='Database',
  description='Hands-on guide to SQL for querying, inserting, updating, and managing relational databases.'
  WHERE title='SQL Fundamentals';

UPDATE books SET publisher='Pearson', edition='5th Edition', category='Networking',
  description='Classic textbook on computer networking covering protocols and network security fundamentals.'
  WHERE title='Computer Networks';

UPDATE books SET publisher='McGraw Hill Education', edition='5th Edition', category='Networking',
  description='Explores data communication principles, network models, and internetworking.'
  WHERE title='Data Communications and Networking';

UPDATE books SET publisher='Addison-Wesley', edition='1st Edition', category='Networking',
  description='Definitive guide to the TCP/IP protocol suite with detailed packet-level analysis.'
  WHERE title='TCP/IP Illustrated';

UPDATE books SET publisher='Wiley', edition='9th Edition', category='Operating Systems',
  description='Covers process management, memory management, file systems, and I/O with OS case studies.'
  WHERE title='Operating Systems';

UPDATE books SET publisher='Pearson', edition='4th Edition', category='Operating Systems',
  description='Examines the design and implementation of modern OS internals including processes and threads.'
  WHERE title='Modern Operating Systems';

UPDATE books SET publisher='Wiley', edition='10th Edition', category='Operating Systems',
  description='Comprehensive coverage of OS principles with programming projects and case studies.'
  WHERE title='Operating System Concepts';

UPDATE books SET publisher='Pearson', edition='10th Edition', category='Software Engineering',
  description='Covers the full software development lifecycle including requirements, design, testing, and agile methods.'
  WHERE title='Software Engineering';

UPDATE books SET publisher='McGraw Hill Education', edition='8th Edition', category='Software Engineering',
  description='Practical approach to software engineering with project management and quality assurance.'
  WHERE title='Software Engineering Practitioner';

UPDATE books SET publisher='Wiley', edition='1st Edition', category='Web Development',
  description='Visual guide to building web pages with HTML5 and CSS3 for front-end beginners.'
  WHERE title='Learning HTML and CSS';

UPDATE books SET publisher='O''Reilly Media', edition='1st Edition', category='Web Development',
  description='Identifies the elegant features of JavaScript while warning about the bad parts.'
  WHERE title='JavaScript The Good Parts';

UPDATE books SET publisher='Packt Publishing', edition='2nd Edition', category='Web Development',
  description='Design patterns and best practices for scalable server-side applications with Node.js.'
  WHERE title='Node.js Design Patterns';

UPDATE books SET publisher='Pearson', edition='3rd Edition', category='Artificial Intelligence',
  description='Leading AI textbook covering search, knowledge representation, and machine learning.'
  WHERE title='Artificial Intelligence';

UPDATE books SET publisher='MIT Press', edition='1st Edition', category='Artificial Intelligence',
  description='Comprehensive reference on deep learning covering neural networks, CNNs, and RNNs.'
  WHERE title='Deep Learning';

UPDATE books SET publisher='McGraw Hill Education', edition='1st Edition', category='Artificial Intelligence',
  description='Foundational text on machine learning algorithms including decision trees and neural networks.'
  WHERE title='Machine Learning';

UPDATE books SET publisher='Khanna Publishers', edition='44th Edition', category='Mathematics',
  description='Engineering mathematics covering calculus, linear algebra, and differential equations.'
  WHERE title='Engineering Mathematics';

UPDATE books SET publisher='Wiley', edition='10th Edition', category='Mathematics',
  description='Advanced engineering mathematics covering vector calculus and numerical methods.'
  WHERE title='Higher Engineering Mathematics';

UPDATE books SET publisher='McGraw Hill Education', edition='7th Edition', category='Mathematics',
  description='Covers logic, sets, combinatorics, and graph theory for computer science students.'
  WHERE title='Discrete Mathematics';

UPDATE books SET publisher='Dhanpat Rai Publications', edition='2nd Edition', category='Physics',
  description='Engineering physics covering mechanics, thermodynamics, optics, and modern physics.'
  WHERE title='Engineering Physics';

UPDATE books SET publisher='Bharati Bhawan', edition='2nd Edition', category='Physics',
  description='Physics book for competitive exam preparation with conceptual problems.'
  WHERE title='Concepts of Physics';

UPDATE books SET publisher='Packt Publishing', edition='3rd Edition', category='Blockchain',
  description='Complete guide to blockchain covering Bitcoin, Ethereum, and smart contracts.'
  WHERE title='Mastering Blockchain';

UPDATE books SET publisher='Apress', edition='1st Edition', category='Blockchain',
  description='Non-technical introduction to blockchain and distributed ledger concepts.'
  WHERE title='Blockchain Basics';

UPDATE books SET publisher='O''Reilly Media', edition='1st Edition', category='Blockchain',
  description='In-depth guide to Ethereum smart contract development and DApps.'
  WHERE title='Mastering Ethereum';

UPDATE books SET publisher='Pearson', edition='1st Edition', category='Cyber Security',
  description='Overview of computer security including cryptography, authentication, and access control.'
  WHERE title='Computer Security';

UPDATE books SET publisher='Pearson', edition='7th Edition', category='Cyber Security',
  description='Covers symmetric and asymmetric cryptography and network security protocols.'
  WHERE title='Cryptography and Network Security';

UPDATE books SET publisher='Springer', edition='4th Edition', category='Competitive Programming',
  description='Algorithms and data structures for programming contests with UVa problem references.'
  WHERE title='Competitive Programming';

UPDATE books SET publisher='Springer', edition='1st Edition', category='Competitive Programming',
  description='Compact handbook of competitive programming techniques and graph algorithms.'
  WHERE title='CP Handbook';

UPDATE books SET publisher='Wiley', edition='4th Edition', category='General Reference',
  description='Authoritative encyclopedia covering the full breadth of computer science.'
  WHERE title='Encyclopedia of Computer Science';

UPDATE books SET publisher='Oxford University Press', edition='2nd Edition', category='General Reference',
  description='Definitive record of the English language for academic writing and research.'
  WHERE title='Oxford English Dictionary';

-- Verify migration
SELECT id, title, category, publisher, edition FROM books ORDER BY id;
