============================================================
LAPTOP ACCESSORIES E-COMMERCE
=============================

PROJECT DESCRIPTION:

A full-stack e-commerce web application for buying laptop
accessories. The application allows users to browse products,
search for products, add items to a cart, place orders, and
view their order history.

FOLDER STRUCTURE:

/laptop_accessories
/WEB-INF
/classes  -> Compiled Java class files
/lib      -> Required JAR dependencies
web.xml   -> Servlet configuration

/src
/com/ecommerce -> Java source code

index.html      -> Frontend
setup.sql       -> Database setup script
build.bat       -> Backend compilation script
README.txt      -> Project information

TECHNOLOGIES USED:

* Frontend: React.js, Tailwind CSS, HTML, JavaScript
* Backend: Java Servlets
* Database: MySQL
* Server: Apache Tomcat 9
* Libraries: MySQL Connector, Gson, Servlet API

FEATURES:

* User Registration and Login
* User Session Management
* Product Catalog
* Product Search
* Shopping Cart
* Checkout
* Order Placement
* Order History
* Admin Dashboard

HOW TO RUN:

1. Start MySQL.

2. Create the database by running:

   mysql -u root -p < setup.sql

3. Run build.bat to compile the Java backend.

4. Start Apache Tomcat.

5. Deploy the laptop_accessories folder in the Tomcat
   webapps directory.

6. Open the application in a browser:

   http://localhost:8080/laptop_accessories/

LOGIN:

Admin:
Username: admin
Password: admin123

User:
Create a new account using the Register option.

DATABASE:

The setup.sql file contains the database and table
configuration required for the application.

DEVELOPER:

Vaishnavi Chaudhari

GitHub:
https://github.com/vaishhu29

============================================================
