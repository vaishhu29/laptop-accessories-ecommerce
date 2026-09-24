# Laptop Accessories E-commerce

A full-stack e-commerce web application for buying laptop accessories such as bags, keyboards, cooling pads, SSDs, and other computer accessories.

## Features

* User registration and login
* User profile management
* Browse laptop accessories
* Search and filter products
* Product details
* Shopping cart
* Checkout and order placement
* Order history
* MySQL database integration
* Session-based authentication
* Responsive dark-themed interface

## Technology Used

* **Frontend:** React.js, Tailwind CSS, HTML, CSS, JavaScript
* **Backend:** Java Servlets, JSP
* **Database:** MySQL 8.0
* **Server:** Apache Tomcat 9
* **Build:** Batch script (`build.bat`)

## Project Structure

```text
laptop-accessories-ecommerce/
│
├── WEB-INF/
├── src/
│   └── com/ecommerce/
├── index.html
├── setup.sql
├── build.bat
└── README.md
```

## Database Setup

1. Install MySQL 8.0.
2. Open MySQL.
3. Run the `setup.sql` file:

```bash
mysql -u root -p < setup.sql
```

This will create the required database and tables.

## How to Run

### 1. Setup the Database

Run:

```bash
mysql -u root -p < setup.sql
```

### 2. Compile the Project

Run:

```bash
build.bat
```

### 3. Deploy on Tomcat

Copy the project folder into the Tomcat `webapps` directory.

Start Apache Tomcat and open:

```text
http://localhost:8080/laptop_accessories/
```

## Project Highlights

* Java Servlet-based backend
* MySQL database for storing users, products, and orders
* Search and filtering for products
* Complete shopping and checkout flow
* Order history for users
* Simple dark-themed user interface

## Developer

**Vaishnavi Chaudhari**

GitHub: https://github.com/vaishhu29
