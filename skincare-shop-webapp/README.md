# Skincare Shop WebApp (Java Spring Boot & JavaFX)

Welcome to the Skincare Shop WebApp! This is a modern, premium web application (with a JavaFX desktop wrapper) built to manage and showcase skincare products, services, and customer orders. It leverages a powerful Spring Boot backend, Spring Data JPA for database interactions, and an elegant Thymeleaf front end.

## 🚀 Prerequisites

To successfully run and develop this application locally, you will need to install the following software on your machine:

1. **Java Development Kit (JDK) 17 or higher**
   - **Why?** The application is built using Java 17. 
   - **Download:** [Oracle JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or [Eclipse Temurin (Adoptium)](https://adoptium.net/temurin/releases/?version=17).
2. **MySQL Server**
   - **Why?** We use a MySQL database to securely store products, categories, orders, customers, and user credentials.
   - **Download:** [MySQL Community Server](https://dev.mysql.com/downloads/mysql/). *Note: You can also use MySQL Workbench to easily view and manage your tables.*
3. **An IDE (Integrated Development Environment) (Optional but Highly Recommended)**
   - **Why?** To easily read, edit, and run the code.
   - **Options:** [IntelliJ IDEA (Community Edition is free)](https://www.jetbrains.com/idea/download/), [Eclipse IDE](https://www.eclipse.org/downloads/), or [Visual Studio Code](https://code.visualstudio.com/) with the Extension Pack for Java.

## ⚙️ Database Configuration

Before starting the application, you must set up the MySQL database:

1. Open your MySQL client (like MySQL Workbench) or terminal.
2. Create a new database named `skincare_shop`:
   ```sql
   CREATE DATABASE skincare_shop;
   ```
3. Make sure your `src/main/resources/application.properties` matches your MySQL credentials. By default, it expects:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/skincare_shop?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=root
   spring.datasource.password=H@kDev04
   ```
   *(Update the password if your local MySQL root password is different).*

## 🏃 Running the Application

This project uses Gradle. You do not need to install Gradle manually; the included Gradle Wrapper (`gradlew`) handles everything.

### 1. Running as a Web Application (Spring Boot Server)
To start the backend server, run the following command in your terminal from the project root directory:

**On Windows:**
```powershell
.\gradlew.bat bootRun
```

**On macOS/Linux:**
```bash
./gradlew bootRun
```

Once running, open your web browser and navigate to: `http://localhost:8080`

### 2. Running as a Desktop Application (JavaFX)
Since this project includes a JavaFX wrapper for a standalone desktop experience, you can launch the desktop UI using the provided PowerShell script:

**On Windows:**
```powershell
.\launch-desktop.ps1
```

## 🗄️ Project Structure

- `src/main/java/com/skincareshop/entity`: Contains the database models (Product, Customer, Order, Category, etc.).
- `src/main/java/com/skincareshop/repository`: Contains the Spring Data JPA interfaces for database CRUD operations.
- `src/main/java/com/skincareshop/controller`: Handles the web routing and API endpoints.
- `src/main/resources/templates`: Contains the Thymeleaf HTML templates for the UI.
- `src/main/resources/static`: Contains CSS, JavaScript, and image assets.
- `uploads/`: The directory where dynamically uploaded product/service images are stored locally.

## 🛠️ Building for Production

To create an executable JAR file for deployment:

**On Windows:**
```powershell
.\gradlew.bat build -x test
```
The compiled JAR will be located in the `build/libs/` directory.

---
*Happy Coding!* 🌿✨
