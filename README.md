# Inventory Management System
**HCLTech Career Shaper – Java Full Stack project**  
**Batch:** ABES_JAS26_FSD JAVA_Batch 02  
**Author:** Sanyam Vats

## Features
- Add, view, update and delete products
- Store product name, unique SKU, category, price, quantity and reorder threshold
- Search by product name, SKU or category
- Display low-stock products
- Increase/decrease stock while preventing negative inventory
- Dashboard counts and stock status
- REST API validation and centralised error handling

## Technology
Java 17, Spring Boot 3.3, Spring Web, Spring Data JPA, H2, HTML5, CSS3, JavaScript, Maven and JUnit 5.

## Run locally
Prerequisites: JDK 17+ and Maven 3.8+.
```bash
mvn spring-boot:run
```
Open http://localhost:8080. Run tests using `mvn test`.

H2 console: http://localhost:8080/h2-console  
JDBC URL: `jdbc:h2:mem:inventorydb` | User: `sa` | Password: blank.  
Note: H2 is in-memory; records reset when the application stops.

## REST API
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/products` | List products |
| GET | `/api/products/{id}` | Get one product |
| POST | `/api/products` | Create product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |
| GET | `/api/products/search?keyword=mouse` | Search products |
| GET | `/api/products/low-stock` | List products at/below reorder threshold |
| PATCH | `/api/products/{id}/stock?change=10` | Adjust stock (negative change removes stock) |

### Example POST JSON
```json
{
  "name": "Wireless Mouse",
  "sku": "WM-1001",
  "category": "Accessories",
  "price": 799.00,
  "quantity": 25,
  "reorderLevel": 5
}
```

## Project structure
```text
Inventory_Management_System/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/sanyam/inventory/
    │   │   ├── InventoryManagementApplication.java
    │   │   ├── controller/ProductController.java
    │   │   ├── exception/
    │   │   ├── model/Product.java
    │   │   ├── repository/ProductRepository.java
    │   │   └── service/InventoryService.java
    │   └── resources/
    │       ├── application.properties
    │       └── static/
    │           ├── index.html
    │           ├── style.css
    │           └── app.js
    └── test/java/com/sanyam/inventory/
        └── InventoryManagementApplicationTests.java
```

## Validation
Product name, SKU and category are required. Price, quantity and reorder level cannot be negative. SKU must be unique. Stock cannot be reduced below zero. Missing products return HTTP 404, invalid data returns HTTP 400 and duplicate SKU returns HTTP 409.

## Academic integrity
Review and understand each file, run the project and tests, and follow your trainer's rules for AI-assisted work. Personalise the project and do not claim tests passed unless you have run them.
