# Webstore Admin API

This API is a personal assignment part of a database solutions course. It's purpose is to provide API endpoints for webstore's admin users.

## API Endpoints

### Product management

| HTTP method | Endpoint | Description | Example |
|---|---|---|---|
| GET | `/products` | Retrieves all products | `/products` |
| GET | `/products/{id}` | Retrieves a product by ID | `/products/5` |
| GET | `/products/category/{categoryId}` | Retrieves products in a category | `/products/category/2` |
| GET | `/products/supplier/{supplierId}` | Retrieves products from a supplier | `/products/supplier/3` |
| GET | `/products?stockQuantity={quantity}&operator={operator}` | Filters products by stock quantity | `/products?stockQuantity=21&operator=lt` |
| POST | `/products` | Adds a new product | See example below |
| PUT | `/products/{id}` | Updates a product | See example below |
| DELETE | `/products/{id}` | Deletes a product | `/products/5` |

#### Filtering by stock quantity

Products can be filtered by stock quantity using the
`stockQuantity` and `operator` query parameters.

Supported operators:

- `lt` = less than (`<`)
- `gt` = greater than (`>`)

For example:

```http
GET /products?stockQuantity=21&operator=lt
```

#### Create a new product

```http
POST /products
Content-Type: application/json

{
  "name": "Test Product",
  "description": "This is a test product",
  "price": 19.99,
  "stockQuantity": 20,
  "categoryId": 1,
  "supplierId": 1
}
```

#### Update a product

```http
PUT /products/1005
Content-Type: application/json

{
  "name": "Updated Test Product",
  "description": "This is an updated description",
  "price": 21.69,
  "stockQuantity": 20,
  "categoryId": 1,
  "supplierId": 1
}
```

### Category management
| HTTP method | Endpoint                                       | Description                        | Example           |
|---|------------------------------------------------|------------------------------------|-------------------|
| GET | `/categories`                                  | Retrieves all categories           | `/categories`     |
| GET | `/categories/{id}`                             | Retrieves a category by ID         | `/categories/3`   |
| POST | `/categories`                                  | Adds a new category                | See example below |
| PUT | `/categories/{id}`                             | Updates a category                 | See example below |
| DELETE | `/categories/{id}`                                       | Deletes a category                         | `/categories/11`  |

#### Create a category
```http
POST /categories
Content-Type: application/json

{
  "name": "New category",
  "description": "A description of this category"
}
```

#### Update a category
```http
PUT /categories/11
Content-Type: application/json

{
  "name": "Updated category",
  "description": "This description is updated"
}
```

### Customer management
| HTTP method | Endpoint                                      | Description                        | Example           |
|---|-----------------------------------------------|------------------------------------|-------------------|
| GET | `/customers`                                  | Retrieves all customers            | `/customers`      |
| GET | `/customers/{id}`                             | Retrieves customer by ID           | `/customers/999`  |
| POST | `/customers`                                  | Adds new customer                  | See example below |
| PUT | `/customers/{id}`                             | Updates a customer                 | See example below |
| DELETE | `/customers/{id}`                                      | Deletes a customer                         | `/customers/999`  |

#### Create a customer
```
POST http://localhost:8081/customers
Content-Type: application/json

{
  "firstName": "Test",
  "lastName": "Customer",
  "email": "test@customer.com",
  "phone": "0401234111"
}
```

#### Update a customer
```
PUT http://localhost:8081/customers/999
Content-Type: application/json

{
  "firstName": "Updated",
  "lastName": "Customer",
  "email": "updated@test.com",
  "phone": "0401111311"
}
```

### CustomerAddress management

| HTTP method | Endpoint                                   | Description                           | Example                         |
| ----------- | ------------------------------------------ | ------------------------------------- |---------------------------------|
| GET         | `/customeraddresses/{id}`                  | Retrieves a customer address by ID    | `/customeraddresses/100002`     |
| GET         | `/customeraddresses/customer/{customerId}` | Retrieves all addresses of a customer | `/customeraddresses/customer/8` |
| POST        | `/customeraddresses`                       | Adds a new customer address           | See example below               |
| PUT         | `/customeraddresses/{id}`                  | Updates a customer address            | See example below               |
| DELETE      | `/customeraddresses/{id}`                  | Deletes a customer address            | `/customeraddresses/100002`     |

#### Create a customer address

```http
POST /customeraddresses
Content-Type: application/json

{
  "customerId": 11,
  "streetAddress": "Mannerheimintie 20",
  "postalCode": "00100",
  "city": "Helsinki",
  "country": "Finland"
}
```

#### Update a customer address

```http
PUT /customeraddresses/100002
Content-Type: application/json

{
  "customerId": 11,
  "streetAddress": "Updated Address 123",
  "postalCode": "00100",
  "city": "Helsinki",
  "country": "Finland"
}
```

### SupplierAddress management

| HTTP method | Endpoint | Description | Example |
|---|---|---|---|
| GET | `/supplieraddresses/{id}` | Retrieves a supplier address by ID | `/supplieraddresses/1` |
| GET | `/supplieraddresses/supplier/{supplierId}` | Retrieves all addresses of a supplier | `/supplieraddresses/supplier/1` |
| POST | `/supplieraddresses` | Adds a new supplier address | See example below |
| PUT | `/supplieraddresses/{id}` | Updates a supplier address | See example below |
| DELETE | `/supplieraddresses/{id}` | Deletes a supplier address | `/supplieraddresses/101` |

#### Create a supplier address

```http
POST /supplieraddresses
Content-Type: application/json

{
  "supplierId": 1,
  "streetAddress": "Supplier Address 23",
  "postalCode": "00100",
  "city": "Helsinki",
  "country": "Finland"
}
```

#### Update a supplier address
````http
PUT /supplieraddresses/101
Content-Type: application/json

{
  "supplierId": 1,
  "streetAddress": "Updated Supplier Address 10",
  "postalCode": "00100",
  "city": "Helsinki",
  "country": "Finland"
}
````
