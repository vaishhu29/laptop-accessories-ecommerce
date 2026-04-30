CREATE DATABASE IF NOT EXISTS laptop_accessories_db;
USE laptop_accessories_db;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    full_name VARCHAR(100),
    role VARCHAR(20) DEFAULT 'user'
);

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    image_url VARCHAR(255),
    category VARCHAR(50)
);

CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'Delivered'
);

CREATE TABLE order_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    product_name VARCHAR(255),
    price DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE
);

INSERT INTO users (username, password, email, full_name, role) 
VALUES ('admin', 'admin123', 'admin@techgear.pro', 'Tech Master', 'admin');

-- INSERTING ALL LISTED PRODUCTS (100+)
INSERT INTO products (name, description, price, stock_quantity, image_url, category) VALUES 
('Laptop Backpack', 'Durable and water-resistant laptop backpack', 45.99, 100, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400', 'Bags'),
('Laptop Sleeve', 'Slim protective laptop sleeve', 19.99, 150, 'https://images.unsplash.com/photo-1544006659-f0b21884cb1d?w=400', 'Bags'),
('Laptop Messenger Bag', 'Professional messenger bag for laptops', 39.99, 80, 'https://images.unsplash.com/photo-1544816153-12ad5d713312?w=400', 'Bags'),
('Hard Shell Laptop Case', 'Heavy-duty protection for your laptop', 29.99, 60, 'https://images.unsplash.com/photo-1512499617640-c74ae3a79d37?w=400', 'Bags'),
('Waterproof Laptop Cover', 'Silicon waterproof cover for laptop', 12.99, 200, 'https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=400', 'Protection'),
('Keyboard Cover', 'Transparent silicone keyboard protector', 8.50, 300, 'https://images.unsplash.com/photo-1587829741301-dc798b83aca2?w=400', 'Protection'),
('Screen Protector', 'Anti-glare tempered glass screen protector', 15.00, 250, 'https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=400', 'Protection'),
('Laptop Skin', 'Decorative vinyl skin for personalization', 14.50, 400, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Decoration'),
('Anti-theft Laptop Bag', 'Secure bag with hidden zippers', 55.00, 40, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400', 'Bags'),
('Laptop Stand', 'Adjustable aluminum laptop stand', 35.00, 100, 'https://images.unsplash.com/photo-1621252179027-94459d278660?w=400', 'Stands'),
('Adjustable Laptop Stand', 'Height adjustable ergonomic stand', 42.99, 85, 'https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=400', 'Stands'),
('Foldable Laptop Stand', 'Portable and foldable travel stand', 25.00, 120, 'https://images.unsplash.com/photo-1616353075d60-219932c1f4ee?w=400', 'Stands'),
('Cooling Pad', 'Quiet cooling pad with dual fans', 29.99, 90, 'https://images.unsplash.com/photo-1587202372775-e229f172b9d7?w=400', 'Cooling'),
('RGB Cooling Pad', 'Gaming cooling pad with RGB lighting', 39.99, 50, 'https://images.unsplash.com/photo-1542751371-adc38448a05e?w=400', 'Cooling'),
('Cooling Vacuum Fan', 'External exhaust fan for laptops', 18.00, 40, 'https://images.unsplash.com/photo-1587202372775-e229f172b9d7?w=400', 'Cooling'),
('Laptop Desk Table', 'Bed desk for laptop work', 32.50, 70, 'https://images.unsplash.com/photo-1530124560676-586cad320bb0?w=400', 'Furniture'),
('Ergonomic Lap Desk', 'Cushioned lap desk with wrist rest', 38.00, 60, 'https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=400', 'Furniture'),
('External Keyboard', 'Full-size USB external keyboard', 24.99, 110, 'https://images.unsplash.com/photo-1587829741301-dc798b83aca2?w=400', 'Input'),
('Mechanical Keyboard', 'RGB mechanical gaming keyboard', 79.99, 45, 'https://images.unsplash.com/photo-1511467687858-23d96c32e4ae?w=400', 'Input'),
('Wireless Keyboard', 'Bluetooth slim wireless keyboard', 49.99, 80, 'https://images.unsplash.com/photo-1560891960-938f6b804618?w=400', 'Input'),
('Wired Mouse', 'Optical wired USB mouse', 12.99, 200, 'https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400', 'Input'),
('Wireless Mouse', '2.4GHz wireless optical mouse', 22.99, 150, 'https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=400', 'Input'),
('Bluetooth Mouse', 'Dual-mode Bluetooth mouse', 34.50, 90, 'https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400', 'Input'),
('Gaming Mouse', 'High DPI RGB gaming mouse', 55.00, 60, 'https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=400', 'Input'),
('Mouse Pad', 'Anti-slip fabric mouse pad', 7.99, 500, 'https://images.unsplash.com/photo-1544450173-8c8728a3f8c9?w=400', 'Accessories'),
('RGB Mouse Pad', 'Large gaming mat with RGB edges', 24.99, 100, 'https://images.unsplash.com/photo-1612444533732-4742f9bd7084?w=400', 'Accessories'),
('Vertical Mouse', 'Ergonomic vertical optical mouse', 39.00, 40, 'https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400', 'Input'),
('Stylus Pen', 'Precision digital stylus pen', 19.50, 150, 'https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=400', 'Input'),
('Touchpad External', 'Multi-touch external trackpad', 65.00, 30, 'https://images.unsplash.com/photo-1541140532154-b024d715b909?w=400', 'Input'),
('Numeric Keypad', 'External USB numeric keypad', 18.99, 70, 'https://images.unsplash.com/photo-1587829741301-dc798b83aca2?w=400', 'Input'),
('Laptop Charger', 'Universal 65W laptop charger', 35.00, 120, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('Universal Adapter', 'Multi-plug universal power adapter', 25.99, 100, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('Power Bank for Laptop', '60000mAh high capacity power bank', 89.00, 50, 'https://images.unsplash.com/photo-1609091839311-d536801527df?w=400', 'Power'),
('USB Charging Cable', 'Braided 3-in-1 charging cable', 9.99, 500, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Cables'),
('Extension Board', '6-socket surge protection board', 22.00, 100, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('Surge Protector', 'Individual switch surge protector', 15.50, 150, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('Battery Replacement', 'Generic replacement laptop battery', 45.00, 30, 'https://images.unsplash.com/photo-1581092160562-40aa08e78837?w=400', 'Power'),
('Car Laptop Charger', 'DC to AC laptop car adapter', 28.00, 40, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('USB-C Charger', '100W PD fast charging USB-C brick', 49.99, 100, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('Fast Charging Adapter', 'Compact 65W GaN adapter', 39.50, 120, 'https://images.unsplash.com/photo-1610492419364-7935f3089606?w=400', 'Power'),
('USB Hub', '4-port USB 3.0 data hub', 15.99, 200, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('USB-C Hub', '7-in-1 multi-port USB-C hub', 45.00, 150, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('Docking Station', 'Dual monitor docking station', 120.00, 30, 'https://images.unsplash.com/photo-1563770660941-20978e870e9b?w=400', 'Connectivity'),
('HDMI Adapter', 'USB-C to HDMI 4K adapter', 18.50, 250, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('VGA Adapter', 'USB to VGA converter', 14.00, 100, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('Ethernet Adapter', 'Gigabit Ethernet USB adapter', 19.99, 150, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Connectivity'),
('Thunderbolt Dock', 'Premium Thunderbolt 4 docking station', 250.00, 15, 'https://images.unsplash.com/photo-1563770660941-20978e870e9b?w=400', 'Connectivity'),
('Card Reader', 'USB 3.0 SD/TF card reader', 12.00, 200, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('Multiport Adapter', 'Compact travel multiport adapter', 35.00, 100, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('OTG Adapter', 'USB-C to USB-A OTG adapter', 6.99, 500, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Connectivity'),
('External Hard Drive', '1TB portable external hard drive', 55.00, 100, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('External SSD', '500GB high-speed external SSD', 89.99, 80, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('USB Flash Drive', '64GB USB 3.0 thumb drive', 14.50, 400, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('Memory Card', '128GB MicroSD card with adapter', 22.99, 300, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('SSD Enclosure', 'M.2 NVMe SSD to USB enclosure', 28.00, 70, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('Hard Drive Case', 'Padded case for external drives', 9.99, 150, 'https://images.unsplash.com/photo-1512499617640-c74ae3a79d37?w=400', 'Storage'),
('Backup Drive', '2TB desktop backup drive', 85.00, 40, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('Portable Storage Hub', 'All-in-one storage and hub', 65.00, 30, 'https://images.unsplash.com/photo-1531297484001-80022131f5a1?w=400', 'Storage'),
('NAS Storage Device', 'Home cloud NAS storage system', 199.00, 10, 'https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=400', 'Storage'),
('Data Transfer Cable', 'High speed data link cable', 15.00, 100, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Cables'),
('Headphones', 'Over-ear noise cancelling headphones', 59.99, 100, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400', 'Audio'),
('Earphones', 'Wired in-ear noise isolating earphones', 15.00, 200, 'https://images.unsplash.com/photo-1546435770-a3e426bf472b?w=400', 'Audio'),
('Bluetooth Headset', 'Wireless office Bluetooth headset', 45.00, 80, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400', 'Audio'),
('Gaming Headset', 'Surround sound gaming headset with mic', 65.00, 50, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400', 'Audio'),
('External Microphone', 'USB condenser microphone for streaming', 49.99, 40, 'https://images.unsplash.com/photo-1590602847861-f357a9332bbc?w=400', 'Audio'),
('USB Microphone', 'Plug and play USB desktop mic', 25.00, 90, 'https://images.unsplash.com/photo-1590602847861-f357a9332bbc?w=400', 'Audio'),
('Webcam', '1080p HD external webcam', 39.99, 120, 'https://images.unsplash.com/photo-1588615419957-bc0c29a8a811?w=400', 'Video'),
('Ring Light', 'Desktop ring light for video calls', 29.50, 100, 'https://images.unsplash.com/photo-1590602847861-f357a9332bbc?w=400', 'Video'),
('Bluetooth Speaker', 'Portable wireless Bluetooth speaker', 35.00, 150, 'https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=400', 'Audio'),
('Soundbar', 'Compact computer soundbar', 45.00, 60, 'https://images.unsplash.com/photo-1545454675-3531b543be5d?w=400', 'Audio'),
('Wi-Fi Adapter', 'Dual band USB Wi-Fi adapter', 19.99, 150, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('USB Wi-Fi Dongle', 'Nano USB wireless adapter', 12.00, 300, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Portable Router', 'Travel wireless hotspot router', 45.00, 40, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Ethernet Cable', 'CAT6 5m Ethernet network cable', 9.50, 500, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Cables'),
('Network Switch', '5-port gigabit desktop switch', 28.00, 70, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Signal Booster', 'Wi-Fi range extender booster', 35.00, 80, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Hotspot Device', '4G LTE portable hotspot', 75.00, 30, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('LAN Cable', '10m flat LAN cable', 14.00, 200, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Cables'),
('Network Extender', 'Powerline network adapter kit', 55.00, 40, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Modem', 'High speed cable modem', 89.00, 20, 'https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=400', 'Network'),
('Cleaning Kit', 'Screen and keyboard cleaning kit', 15.00, 300, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Microfiber Cloth', 'High quality microfiber cleaning cloth', 4.50, 1000, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Keyboard Cleaning Gel', 'Reusable dust cleaning gel', 9.99, 400, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Screen Cleaning Spray', 'Anti-static screen cleaner spray', 12.00, 250, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Air Blower', 'Manual dust air blower', 10.00, 150, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Brush Cleaner', 'Small antistatic brush set', 7.50, 300, 'https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=400', 'Cleaning'),
('Laptop Lock', 'Kensington style cable lock', 24.00, 100, 'https://images.unsplash.com/photo-1555529731-11913c42304b?w=400', 'Security'),
('Cable Organizer', 'Magnetic cable clips set', 12.50, 400, 'https://images.unsplash.com/photo-1531297172814-af260eeaaeb8?w=400', 'Accessories'),
('Desk Mat', 'Large leather desk mat', 28.00, 120, 'https://images.unsplash.com/photo-1612444533732-4742f9bd7084?w=400', 'Furniture'),
('Laptop Holder Vertical', 'Vertical space-saving laptop stand', 32.00, 60, 'https://images.unsplash.com/photo-1621252179027-94459d278660?w=400', 'Stands'),
('External Monitor', '24 inch 1080p IPS monitor', 149.00, 30, 'https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=400', 'Video'),
('Portable Monitor', '15.6 inch USB-C portable monitor', 179.00, 20, 'https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=400', 'Video'),
('Projector', 'Mini portable LED projector', 120.00, 15, 'https://images.unsplash.com/photo-1517602302552-47126240e30c?w=400', 'Video'),
('External GPU (eGPU)', 'Thunderbolt 3 eGPU enclosure', 350.00, 5, 'https://images.unsplash.com/photo-1591405351990-4726e331f141?w=400', 'Hardware'),
('Docking Station Advanced', 'Quad display 100W PD docking station', 189.00, 10, 'https://images.unsplash.com/photo-1563770660941-20978e870e9b?w=400', 'Connectivity'),
('USB Fan', 'Small flexible USB cooling fan', 9.00, 500, 'https://images.unsplash.com/photo-1587202372775-e229f172b9d7?w=400', 'Cooling'),
('Laptop Light Bar', 'Screen hanging monitor light bar', 39.00, 100, 'https://images.unsplash.com/photo-1590602847861-f357a9332bbc?w=400', 'Video'),
('Privacy Screen Filter', 'Magnetic privacy screen filter', 35.00, 150, 'https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=400', 'Protection'),
('Fingerprint Scanner USB', 'Mini USB fingerprint security key', 25.00, 100, 'https://images.unsplash.com/photo-1555529731-11913c42304b?w=400', 'Security');
select * from user