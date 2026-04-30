============================================================
TECHGEAR LAPTOP ACCESSORIES - PROJECT INFO
============================================================

FOLDER STRUCTURE:
/laptop_accessories
  /WEB-INF
    /classes  -> Compiled .class files
    /lib      -> Jar dependencies (MySQL, Gson, Servlet API)
    web.xml   -> Servlet configuration
  /src
    /com/ecommerce -> Java Source Code
  index.html  -> Frontend (React + Tailwind)
  setup.sql   -> Database setup script
  build.bat   -> Compilation script

HOW TO RUN:
1. Run MySQL and execute 'setup.sql'.
2. Run 'build.bat' to compile the backend.
3. Start Tomcat and visit: http://localhost:8080/laptop_accessories/

FEATURES:
- User Authentication (Login/Register)
- Product Catalog with Search
- Shopping Cart & Checkout
- Order History
- Admin Dashboard (Login as 'admin')

CREDENTIALS:
- Admin: admin / admin123
- User: Create your own in the Register tab.

Built by: Antigravity AI
============================================================
