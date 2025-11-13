<h1 align="center"><b>Direct Clothing</b></h1>

<p align="center">
    A web application featuring the mock clothing brand Direct Clothing.
</p>

## About the Project
DirectClothing is a web application featuring a clothing e-commerce site.

- *<u>When a user visits the site</u>*, they will be brought to the landing page showcasing the different clothing catalogs available.

- *<u>Visiting a catalog</u>* will let the user view various clothing items organized by normal-priced items, monthly specials, and close-out items.

<p align="center"><img src="readme-images/catalog.png" alt="Clothing items page" align="center" width="650"></p>

- *<u>When the user checks out</u>*, they are redirected to a page summarizing their shopping cart items, prices for each item, and the total price of the order. Here, they can freely change item quantity or remove them from the cart entirely.

<p align="center"><img src="readme-images/checkout.png" alt="Check out page" align="center" width="650"></p>

- *<u>When the user wishes to place an order</u>*, they must fill out payment information before placing the order.

<p align="center"><img src="readme-images/payment.png" alt="Payment" align="center" width="650"></p>

## How It's Made

### Overview
The web app is built with a `Java` back-end powered by `Spring Boot`, which comes with an **embedded Tomcat server**. `HTML`, `CSS`, and `Vanilla JS` were used for the front-end. For dynamic web content, the `Thymeleaf` template engine is used to inject websites with dynamic data. The `Apache Maven` build tool is used to manage dependencies and to package the app into a standalone JAR file.

### Summary of Languages Used:
- **Front-end:** HTML, CSS, JS
- **Back-end:** Java

### Summary of Other Tech Used:
- **Back-end framework:** Spring Boot (Spring framework)
- **Web Server:** Tomcat (Embedded, courtesy of Spring Boot)
- **Template engine:** Thymeleaf
- **Build Tool and Dependency Management:** Apache Maven

## Lessons Learned
The Direct Clothing e-commerce website is my first ever web app, creating it introduced me to many new things about tech which I was not aware of before. These new things include:

- Introduced to **Spring Boot** and **Spring framework**
    - Learned about the **Model-View-Controller (MVC)** software design pattern
    - Learned about the concept of **Dependency Injection**
    - Learned about **HTTP requests** and mapping URIs to **Controller methods**
- Introduced to the **Apache Maven** build tool
    - Learned about dependency management through `pom.xml`
    - Learned about Apache Maven's **standard directory layout**
- Introduced to the **Thymeleaf** template engine
    - Learned about **Thymeleaf experssion syntax** and **dynamic HTML templates**
- Introduced to **JavaScript**
    - Learned the basics of JS including **syntax** and **constructs**
    - Learned about the basics of the **Fetch API**

## Installation

### On Host
1. Install the Java SE Development Kit 23 or later
2. Install Apache Maven 3.9.9 or later
3. Clone the repository and run the app:
    - Option 1: with `mvn spring-boot:run`
        ```bash
        git clone https://github.com/gabbrealz/Direct-Clothing.git
        cd Direct-Clothing/project
        mvn spring-boot:run
        ```
    - Option 2: with `mvn clean package` then run the produced JAR file
        ```bash
        git clone https://github.com/gabbrealz/Direct-Clothing.git
        cd Direct-Clothing/project
        mvn clean package
        java -jar target/directclothing-1.0.0.jar
        ```

### On Docker
1. Install Docker version 28.5.1 or later
2. Clone the repository and run the app in a docker container with `docker compose up`:
    ```bash
    git clone https://github.com/gabbrealz/Direct-Clothing.git
    cd Direct-Clothing
    docker compose up
    ```

Visit `http://localhost:8080/` on any web browser to view the web app once the server is running on your machine.

## Contributors (GitHub usernames)
1. gabbrealz **(Author)**
    - Major contributions to the back-end
2. kareru
    - Major contributions to the front-end