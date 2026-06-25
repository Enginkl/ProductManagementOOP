# Product Management System (Java OOP)

A console-based Java application designed to demonstrate fundamental Object-Oriented Programming (OOP) concepts. This project specifically focuses on implementing **Encapsulation** and **Inheritance** through an interactive console menu, allowing users to create and manage different types of products dynamically.

## 📌 Features

* **Interactive Console UI:** Uses the `Scanner` class to provide a dynamic menu system. Users can choose product types, input custom data, and perform operations in a loop until they choose to exit.
* **Encapsulation:** All product data (`id`, `name`, `salePrice`, `cost`, etc.) is kept `private` and accessed only through controlled getter and setter methods.
* **Inheritance:** Specialized product types (`ElectronicProduct`, `ClothingProduct`) inherit common attributes and behaviors from a central `Product` base class, preventing code duplication.
* **Method Overriding:** Subclasses override the `showProductInfo()` method to display both general product information and category-specific details.
* **Business Logic:** Includes encapsulated methods for applying percentage-based discounts and calculating profit margins based on cost and selling price.

## 🏗️ Class Structure

* **`Product` *(Superclass)*:** Contains common fields (`id`, `name`, `salePrice`, `cost`) and core methods like `calculateProfit()`, `applyDiscount()`, and `showProductInfo()`.
  * **`ElectronicProduct` *(Subclass)*:** Extends `Product` and adds specific properties: `brand` and `warrantyMonths`.
  * **`ClothingProduct` *(Subclass)*:** Extends `Product` and adds specific properties: `size` and `fabricType`.
* **`Main`:** The entry point of the application. It handles user input via `Scanner`, creates objects dynamically based on user choices, and navigates through the operation menus.

## 💻 Tech Stack

* **Language:** Java (JDK 8 or higher)
* **IDE:** IntelliJ IDEA
