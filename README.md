# Coding Test Warehouse Management System by Fikrizal Wahyudi

A RESTful API for managing shop inventory, items, variants, pricing, and stock. Built with Java 17 and Spring Boot 3, following clean architecture and best practices.

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA (Hibernate)
- H2 Database (in-memory, easy dev/testing)
- Lombok
- Maven

## How to Run
1. **Clone the repository**
2. **Build & Run**
   ```sh
   mvn spring-boot:run
   ```
3. **Access H2 Console (optional):**
   - URL: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:warehouse`

## API Endpoints

### Item
- `POST   /api/items`           — Create new item
- `GET    /api/items`           — List all items
- `GET    /api/items/{id}`      — Get item by ID
- `PUT    /api/items/{id}`      — Update item
- `DELETE /api/items/{id}`      — Delete item

### Variant
- `POST   /api/variants/items/{itemId}`         — Add variant to item
- `PUT    /api/variants/{variantId}/stock`      — Update stock for variant
- `POST   /api/variants/{variantId}/purchase`   — Purchase variant (reduce stock)

## Step-by-Step: Create & Use an Item (End-to-End)

### 1. Create an Item
Request:
```sh
curl -X POST http://localhost:8080/api/items \
   -H "Content-Type: application/json" \
   -d '{"name":"T-Shirt","description":"Cotton T-shirt"}'
```
Response:
```json
{
   "id": 1,
   "name": "T-Shirt",
   "description": "Cotton T-shirt",
   "variants": []
}
```

### 2. Add a Variant to the Item
Request:
```sh
curl -X POST http://localhost:8080/api/variants/items/1 \
   -H "Content-Type: application/json" \
   -d '{"name":"Red M","price":19.99,"stock":10}'
```
Response:
```json
{
   "id": 1,
   "name": "Red M",
   "price": 19.99,
   "stock": 10
}
```

### 3. Get Item with Variants (for FE display)
Request:
```sh
curl http://localhost:8080/api/items/1
```
Response:
```json
{
   "id": 1,
   "name": "T-Shirt",
   "description": "Cotton T-shirt",
   "variants": [
      {
         "id": 1,
         "name": "Red M",
         "price": 19.99,
         "stock": 10
      }
   ]
}
```

### 4. How to Use in Frontend (FE)
- **Display Item List:** Fetch `/api/items` and render as product cards or table.
- **Show Item Detail:** Fetch `/api/items/{id}` to show item info and all variants (e.g., for a detail page or modal).
- **Add to Cart / Purchase:**
   - When user selects a variant and quantity, call:
      ```js
      fetch('/api/variants/1/purchase?quantity=2', { method: 'POST' })
      ```
   - Handle error if out of stock (response error from backend).
- **Update Stock (Admin):**
   - Use `PUT /api/variants/{variantId}/stock?stock=20` to update stock after restock.

### 5. Error Handling
- if out of stock, backend will return error JSON:
   ```json
   { "error": "Stock is 0, cannot purchase" }
   ```
- show message error on FE when error at purchase action.

---
```sh
# Create Item
curl -X POST http://localhost:8080/api/items \
   -H "Content-Type: application/json" \
   -d '{"name":"T-Shirt","description":"Cotton T-shirt"}'

# Get All Items
curl http://localhost:8080/api/items

# Get Item by ID
curl http://localhost:8080/api/items/1

# Update Item
curl -X PUT http://localhost:8080/api/items/1 \
   -H "Content-Type: application/json" \
   -d '{"name":"T-Shirt Updated","description":"Updated description"}'

# Delete Item
curl -X DELETE http://localhost:8080/api/items/1

# Add Variant to Item
curl -X POST http://localhost:8080/api/variants/items/1 \
   -H "Content-Type: application/json" \
   -d '{"name":"Red M","price":19.99,"stock":10}'

# Update Stock
curl -X PUT "http://localhost:8080/api/variants/1/stock?stock=20"

# Purchase Variant
curl -X POST "http://localhost:8080/api/variants/1/purchase?quantity=2"
```

## Sample Data

### Sample Item Request
```json
{
   "name": "T-Shirt",
   "description": "Cotton T-shirt"
}
```

### Sample Variant Request
```json
{
   "name": "Red M",
   "price": 19.99,
   "stock": 10
}
```

### Sample Item Response
```json
{
   "id": 1,
   "name": "T-Shirt",
   "description": "Cotton T-shirt",
   "variants": [
      {
         "id": 1,
         "name": "Red M",
         "price": 19.99,
         "stock": 10
      }
   ]
}
```

---
## Design Decisions
- **Clean Architecture:** Separation of controller, service, repository, and DTO layers for maintainability.
- **Validation:** Uses Jakarta Bean Validation for request validation.
- **Exception Handling:** Global exception handler for consistent error responses.
- **Lombok:** Reduces boilerplate for entities and DTOs.
- **JPA Relationships:** One-to-many between Item and Variant, with proper foreign key and cascade settings.
- **In-memory H2:** Fast dev/test, can be switched to PostgreSQL for production.

