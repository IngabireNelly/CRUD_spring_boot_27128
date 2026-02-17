# RESTful API Assignment: E-Commerce Product Management System

## Project Information
- **Port**: 8081
- **Base URL**: `http://localhost:8081/api/products`
- **Package**: `auca.ac.rw.restfullApiAssignment`
- **Database**: PostgreSQL (ecommerce)
- **Student**: Ingabire Nelly
- **Course**: RESTful API Development

## API Endpoints

### 1. POST Create New Product
**Endpoint**: `POST /api/products/addProduct`


**Request Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "id": 2,
  "name": "Samsung Galaxy S24 Ultra",
  "description": "Premium Android flagship with S Pen",
  "price": 1199.99,
  "category": "Electronics",
  "stockQuantity": 30,
  "brand": "Samsung"
}
```

**Response**: 201 Created
```
Product added successfully
```

**Screenshot**:
![POST Create Product](screenshots/post-create-product.png)

---

### 2. GET All Products
**Endpoint**: `GET /api/products/getAllProducts`

**Response**: 200 OK
```json
[
  {
    "brand": "Apple",
    "category": "Electronics",
    "description": "Latest iPhone with A17 Pro chip",
    "id": 1,
    "name": "iPhone 15 Pro",
    "price": 999.99,
    "stockQuantity": 50
  },
  {
    "brand": "Samsung",
    "category": "Electronics",
    "description": "Premium Android flagship with S Pen",
    "id": 2,
    "name": "Samsung Galaxy S24 Ultra",
    "price": 1199.99,
    "stockQuantity": 30
  }
]
```

**Screenshot**:
![GET All Products](screenshots/get-all-products.png)

---

### 3. GET Product by ID
**Endpoint**: `GET /api/products/getProduct/{id}`

**Description**:  `GET /api/products/getProduct/1`



**Response**: 200 OK
```json
{
  "brand": "Apple",
  "category": "Electronics",
  "description": "Latest iPhone with A17 Pro chip",
  "id": 1,
  "name": "iPhone 15 Pro",
  "price": 999.99,
  "stockQuantity": 50
}
```



**Screenshot**:
![GET Product by ID](screenshots/get-product-by-id.png)

---

### 4. PUT Update Product
**Endpoint**: `PUT /api/products/updateProduct/{id}`

**Description**:  `PUT /api/products/updateProduct/1`



**Request Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "name": "iPhone 15 Pro",
  "description": "Latest iPhone with A17 Pro chip and titanium design - NOW ON SALE!",
  "price": 899.99,
  "category": "Electronics",
  "stockQuantity": 45,
  "brand": "Apple"
}
```

**Response**: 200 OK
```
Product updated successfully
```

**Screenshot**:
![PUT Update Product](screenshots/put-update-product.png)

---

### 5. DELETE Product
**Endpoint**: `DELETE /api/products/deleteProduct/{id}`

**Description**:  `DELETE /api/products/deleteProduct/2`



**Response**: 200 OK
```
Product deleted successfully
```

**Screenshot**:
![DELETE Product](screenshots/delete-product.png)


---

## Testing with Postman

#### Step 1: Create Sample Products
Use POST endpoint to add these products:

**Product 1: iPhone 15 Pro**
```json
{
  "id": 1,
  "name": "iPhone 15 Pro",
  "description": "Latest iPhone with A17 Pro chip and titanium design",
  "price": 999.99,
  "category": "Electronics",
  "stockQuantity": 50,
  "brand": "Apple"
}
```

**Product 2: Samsung Galaxy S24 Ultra**
```json
{
  "id": 2,
  "name": "Samsung Galaxy S24 Ultra",
  "description": "Premium Android flagship with S Pen",
  "price": 1199.99,
  "category": "Electronics",
  "stockQuantity": 30,
  "brand": "Samsung"
}
```


#### Step 2: View All Products
```
GET http://localhost:8081/api/products/getAllProducts
```

#### Step 3: View Specific Product
```
GET http://localhost:8081/api/products/getProduct/1
```

#### Step 4: Update a Product
```
PUT http://localhost:8081/api/products/updateProduct/1
```
Update the price to 899.99 (sale price)

#### Step 5: Delete a Product
```
DELETE http://localhost:8081/api/products/deleteProduct/2
```

#### Step 6: Verify Changes in Database
Use pgAdmin to view the product table and confirm changes.

---

## Viewing Data in pgAdmin

**Screenshot**:
![pgAdmin Database View](screenshots/pgadmin-view.png)
**Screenshot**:
![Update the Database ](screenshots/database-update.png)
**Screenshot**:
![Delete from Database](screenshots/database-deletion.png)


---



## Project Structure

```
restfullApiAssignment/
├── src/
│   └── main/
│       ├── java/
│       │   └── auca/ac/rw/restfullApiAssignment/
│       │       ├── controller/
│       │       │   └── ProductController.java
│       │       ├── service/
│       │       │   └── ProductService.java
│       │       ├── repository/
│       │       │   └── ProductRepository.java
│       │       ├── modal/ecommerce/
│       │       │   └── Product.java
│       │       └── RestfullApiAssignmentApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```


---


## Testing Checklist

### CRUD Operations
- [ ] ✅ **CREATE**: Successfully add new products
- [ ] ✅ **READ ALL**: Retrieve list of all products
- [ ] ✅ **READ ONE**: Get specific product by ID
- [ ] ✅ **UPDATE**: Modify existing product
- [ ] ✅ **DELETE**: Remove product from catalog

### Database Verification
- [ ] ✅ Data persists after creation
- [ ] ✅ Updates reflect in database
- [ ] ✅ Deletions remove data
- [ ] ✅ Data visible in pgAdmin

---


**Last Updated**: February 17, 2026

---
