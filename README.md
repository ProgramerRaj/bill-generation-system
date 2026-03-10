# Bill Generation System

## Project Overview

The Bill Generation System is a backend application developed using Java and Spring Boot that helps manage customers, products, orders, and billing operations. The system generates GST-based bills for customer purchases and updates product stock only after successful payment to maintain accurate inventory. It also provides automated notifications and reporting features to ensure smooth business operations.

## How the System Works

1. Admin logs into the system.
2. Admin manages customers and products with stock information.
3. When a customer places an order, the system generates a bill with GST calculation.
4. Stock is updated only after successful payment confirmation.
5. The system automatically generates a stock report in CSV format when products are purchased.
6. The stock report is sent to the admin through email.
7. Daily stock report notifications are also sent to the admin via WhatsApp.
8. Notification and reporting tasks are handled using multithreading to improve performance.

## Key Features

* Admin authentication with profile management
* Customer management system
* Product management with stock tracking
* Automatic GST-based bill generation
* Stock updates only after successful payment
* Automatic CSV stock report generation
* Email notification to admin with stock report
* WhatsApp notifications for daily stock updates
* Multithreading implementation for background tasks
* Soft delete functionality for products and customers

## Project Architecture

The project follows a layered architecture to maintain clean and organized code structure.

Controller Layer → Handles REST API requests.</br>
Service Layer → Contains business logic.</br>
Repository Layer → Manages database operations.</br>
DTO Layer → Handles structured data transfer between layers.

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Twilio API (for WhatsApp notifications)
* Java Multithreading

## API Modules

### Authentication APIs

* Admin Login
* Profile management
* Change password

### Customer APIs

* Add Customer
* Update Customer
* Get Customer Details
* Delete Customer

### Product APIs

* Add Product
* Update Product
* View Products
* Delete Product
* Stock Management

### Billing APIs

* Create Order
* Generate Bill with GST
* Payment Processing
* Stock Update after Payment

### Reporting APIs

* Generate Stock Report (CSV)
* Email Stock Report to Admin
* Send Daily Stock Alert to Admin

## Special Functionalities

* Automatic CSV report generation for stock purchases
* Email notification system for stock reports
* WhatsApp notifications for important alerts
* Multithreaded execution for faster background processing
* Accurate inventory management after payment confirmation

## Future Improvements

* Frontend dashboard integration
* Advanced sales analytics
* Role-based authentication (Admin / Staff)
* Downloadable billing reports

## Author

Raj Patel
