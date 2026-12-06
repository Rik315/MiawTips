# MiawTips

A full-stack web application for creator tipping and support, built with **Java 21**, **Spring Boot**, **JDBC**, **MySQL**, and an **HTML/CSS** frontend.

> **Learning Goal:** This project explores transitioning from standalone OOP in Java to a real client-server web architecture—connecting a static HTML/CSS interface to a Java backend and relational MySQL database using Encapsulation and JDBC.

## Features

- **Creator Support Landing Page (`index.html`):** Clean landing page introducing MiawTips and support tiers.
- **Interactive Donation Form (`Donasi.html`):**
  - Quick-select donation preset buttons (`Rp5.000` – `Rp100.000`) with JavaScript auto-fill.
  - Payment method selection (`GoPay`, `DANA`, `QRIS`).
- **OOP Validation (`Donasi.java`):** Enforces encapsulation with private fields and getter/setter validation (non-empty supporter name, positive donation amount, required payment method).
- **Database Persistence (`KoneksiDB.java` & `DonasiController.java`):** Stores validated donation records directly into MySQL using JDBC `PreparedStatement`.
- **Dynamic Confirmation Page (`ProsesBerhasil.html`):** Displays the supporter's name and formatted donation amount upon successful submission.

## Tech Stack

- **Backend:** Java 21 (Eclipse Temurin), Spring Boot (Spring Web)
- **Database:** MySQL (via XAMPP / phpMyAdmin), MySQL Connector/J (JDBC)
- **Frontend:** HTML5, CSS3, Vanilla JavaScript
- **Build Tool:** Apache Maven

## Project Structure

```text
src/
└── main/
    ├── java/com/miawtip/donasi/
    │   ├── DonasiApplication.java   # Spring Boot entry point
    │   ├── DonasiController.java    # Handles POST /kirim-donasi & redirects
    │   ├── Donasi.java              # Encapsulated domain model & validation
    │   └── KoneksiDB.java           # JDBC MySQL connection helper
    └── resources/
        └── static/                  # HTML, CSS, and image assets
