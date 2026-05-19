# Task 1 - First Spring Boot Application (Spring MVC + Thymeleaf)

## Overview

This is a Spring Boot web application built using the Spring MVC design pattern with Thymeleaf as the template engine. The application demonstrates how to create a Spring controller, handle HTTP GET requests, use the `@ResponseBody` annotation, and serve dynamic HTML views.

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Web (Spring MVC)
- Thymeleaf
- Lombok
- Maven

---

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── First_Project_Java_Spring/
│   │       ├── FirstProjectJavaSpringApplication.java
│   │       └── controller/
│   │           └── HelloController.java
│   └── resources/
│       ├── static/
│       │   └── images/
│       │       └── vistula.png
│       ├── templates/
│       │   └── greeting.html
│       └── application.properties
```

---

## How to Run

1. Open the project in IntelliJ IDEA
2. Right-click the project → Maven → Reload Project
3. Run `FirstProjectJavaSpringApplication.java`
4. Open your browser and go to `http://localhost:8080`

---

## Use Cases

### Use Case 1 — GET `/`

**Description:**  
Sends a simple HTTP GET request to the root endpoint. The controller method uses `@ResponseBody` to return a plain text string directly to the browser without rendering any template.

**HTTP Method:** `GET`  
**URL:** `http://localhost:8080/`  
**Expected Response:** Plain text — `Hello Angel, in my first Spring controller.`

**How it works:**  
The `@GetMapping("/")` annotation maps the request to the `hello()` method. The `@ResponseBody` annotation tells Spring to write the return value directly into the HTTP response body instead of looking for a Thymeleaf template.

**Screenshot:**

![GET / endpoint](screenshots/screenshot1.png)

> 📸 *Screenshot shows browser at localhost:8080 displaying: "Hello Angel, in my first Spring controller."*

---

### Use Case 2 — GET `/greeting`

**Description:**  
Sends an HTTP GET request with an optional query parameter `name`. The controller processes the request, adds the name to the Spring Model, and returns the `greeting` Thymeleaf template which renders a dynamic HTML page including the Vistula University logo.

**HTTP Method:** `GET`  
**URL:** `http://localhost:8080/greeting?name=Angel`  
**Expected Response:** HTML page displaying "Hello, Angel!" with Lorem ipsum text and Vistula logo image.

**How it works:**  
The `@GetMapping("/greeting")` annotation maps the request. The `@RequestParam` annotation extracts the `name` query parameter from the URL (defaults to `"World"` if not provided). The value is added to the `Model` object which Thymeleaf uses to render the HTML template dynamically using `th:text`.

**Screenshot:**

![GET /greeting endpoint](screenshots/screenshot2.png)

> 📸 *Screenshot shows browser at localhost:8080/greeting?name=Angel displaying: "Hello, Angel!", Lorem ipsum text, and the Vistula University logo.*

---

## Code Explanation

### `FirstProjectJavaSpringApplication.java`

The main entry point of the Spring Boot application. The `@SpringBootApplication` annotation enables auto-configuration, component scanning, and configuration.

### `HelloController.java`

The controller class marked with `@Controller`. It contains two endpoint methods:

- `hello()` — mapped to `GET /`, uses `@ResponseBody` to return a plain string
- `greeting()` — mapped to `GET /greeting`, accepts a `name` parameter and returns the Thymeleaf view name `"greeting"`

### `greeting.html`

A Thymeleaf HTML template stored in `src/main/resources/templates/`. It uses `th:text` to dynamically render the name passed from the controller via the Model. It also displays a Vistula University logo image served from the `static/images/` directory.

---

## Screenshots

> **Instructions:** Create a `screenshots/` folder in the root of your project and add the following screenshots:
>
> - `screenshot1.png` — browser showing `localhost:8080` with the plain text response
> - `screenshot2.png` — browser showing `localhost:8080/greeting?name=Angel` with the full page including the Vistula logo

---

## Author

Angel  
Akademia Finansów i Biznesu Vistula  
Subject: Java and Spring Framework  
Instructor: mgr inż. Dominik Bielecki