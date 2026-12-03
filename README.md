# Laundry Shop Management System

A Java Swing desktop application using MySQL through XAMPP.

## Requirements

- JDK compatible with the NetBeans project configuration
- Apache NetBeans
- XAMPP with MySQL
- MySQL Connector/J

## Database setup

1. Open XAMPP and start MySQL.
2. Open phpMyAdmin at http://localhost/phpmyadmin.
3. Select the Import tab.
4. Import `database/laundry_shop.sql`.

## MySQL Connector/J

Download MySQL Connector/J and add its JAR file to the project:

1. Right-click the project in NetBeans.
2. Select Properties.
3. Open Libraries.
4. Select Add JAR/Folder.
5. Choose the MySQL Connector/J JAR file.

## Database connection

The current local XAMPP defaults in `DBConnection.java` are:

- Host: localhost
- Port: 3306
- Database: laundry_shop
- Username: root
- Password: blank

If your MySQL account has a password or uses a different port, update `DBConnection.java`.

## Login accounts

Create user accounts in the `users` table. The `password_hash` value must be a SHA-256 hash of the password. The application hashes the entered password before checking it.

This project uses SHA-256 as a simple classroom demonstration. A production application should use a password-hashing algorithm designed for passwords, such as BCrypt or Argon2.
