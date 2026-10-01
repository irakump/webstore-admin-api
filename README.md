# Webstore Admin API

This project includes a REST API for managing a webstore, and it is designed for administrative purposes. The API uses a relational database and provides CRUD operations for the main resources, such as customers, products, suppliers and orders.  

The API was developed individually for a database solutions course. The database schema was provided as part of the course, and it has been extended with additional features, including an event, indexes, a view, a trigger, and tables for order status history and daily sales tracking.

## Table of contents
- [Database](#database)
  - [Database Structure](#database-structure)
  - [Implemented Database Features](#implemented-database-features)
    - [Event](#event)
    - [Indexes](#indexes)
    - [Trigger](#trigger)
    - [View](#view)
    - [Temporal Feature](#temporal-feature)
- [Security](#security)
- [API Endpoints](#api-endpoints)
  - [Customer management](#customer-management)
  - [CustomerAddress management](#customeraddress-management)
  - [Product management](#product-management)
  - [Category management](#category-management)
  - [Supplier management](#supplier-management)
  - [SupplierAddress management](#supplieraddress-management)
  - [Order management](#order-management)
  - [Order item management](#order-item-management)
  - [Sales management](#sales-management)
- [Testing](#testing)


## Database

The API uses a relational database consisting of the following main tables:

- `customers`
- `customeraddresses`
- `products`
- `productcategories`
- `suppliers`
- `supplieraddresses`
- `orders`
- `orderitems`

The database also contains the `contacts` table, which was part of the original database. The table is outside of the scope of this project and therefore is not used by the API.  

The database was extended during the project with the following additional
tables:

- `order_status_history`
- `daily_sales`

The database also contains the `sales_summary` view.

### Implemented Database Features

#### Event

A scheduled event logs the previous day's sales to the `daily_sales` table every day at 00:00. The table stores the date in `sale_date`, the number of orders in `order_count`, the number of items sold in `total_items`, and the total sales amount in `total_sales`. The saved sales summaries can be retrieved using `GET /sales/daily-summary` or `GET /sales/daily-summary/date/{date}`. The MariaDB event scheduler is configured to remain enabled so the event runs automatically.

#### Indexes

Indexes were created to speed up database read operations. Indexes were created on the following columns: `products.stock_quantity`, `orders.status` and `products.name`. Their effect was tested using EXPLAIN SELECT. The `orders.status` index is used by the `/orders/status/{status}` endpoint, but MariaDB does not use the index for the tested query.

#### Trigger

The project includes one trigger for logging order status changes. An additional table, `order_status_history`, was created for this purpose. After each status change, the trigger logs the change. The table includes the columns `id`, `order_id`, `old_status`, `new_status` and `changed_at`, which saves the timestamp of the chance. The saved changes can be viewed using `GET /orders/{id}/status-history`.

#### View

The `sales_summary` view was created from four tables: `orders`, `orderitems`, `products` and `productcategories`. The purpose of the view is to combine sales data from these tables, and to simplify queries. The view is used in `/sales/items` endpoints. More details can be found from [Sales management section](#sales-management).  

#### Temporal feature

As a temporal feature, system versioning was enabled on the `products` table to keep track of historical versions of product data, for example price changes. The API does not include an endpoint to check the historical versions, but they can be viewed manually from the database with the `FOR SYSTEM_TIME ALL` command. For example:  

```sql
SELECT id, name, price, row_start, row_end
FROM products
FOR SYSTEM_TIME ALL;
```
The `row_start` and `row_end` values show the period during which each version of the product record was valid.


## Security

The API currently connects to the database using an admin account with CRUD privileges, configured through the `.env` file. A separate read-only account for `sales_summary`, `products` and `productcategories` tables exists but is not currently used by the API. The API endpoints are not protected by authentication or authorization. As a future improvement, authentication and authorization could be added to secure the API routes and control access based on user permissions.

## API Endpoints

The project includes API endpoints for the following database tables: customeraddresses, customers, daily_sales, order_status_history, orderitems, orders, productcategories, products, sales_summary, supplieraddresses, and suppliers. The table `contacts` is intentionally excluded to keep the scope focused. Note that `sales_summary` is a view, while `daily_sales` and `order_status_history` are additional tables created for daily sales logging and order status change tracking.

### Customer management
| HTTP method | Endpoint | Description | Example | Response format |
|---|---|---|---|---|
| GET | `/customers` | Retrieves all customers | `/customers` | JSON array of Customer objects (200 OK) |
| GET | `/customers/{id}` | Retrieves customer by ID | `/customers/999` | JSON Customer object (200 OK; see response example below) |
| POST | `/customers` | Adds new customer | See example below | JSON Customer object (201 Created) |
| PUT | `/customers/{id}` | Updates a customer | See example below | JSON Customer object (200 OK) |
| DELETE | `/customers/{id}` | Deletes a customer | `/customers/999` | Empty response (204 No Content) |

#### Example response: `GET /customers/999`

```json
{
  "email": "samantha23999@example.org",
  "firstName": "John",
  "id": 999,
  "lastName": "Jensen",
  "phone": "284-440-2160"
}
```

#### Create a customer
```http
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
```http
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

| HTTP method | Endpoint | Description | Example | Response format |
| ----------- | -------- | ----------- | ------- | --------------- |
| GET | `/customeraddresses/{id}` | Retrieves a customer address by ID | `/customeraddresses/100002` | JSON CustomerAddress object (200 OK; see response example below) |
| GET | `/customeraddresses/customer/{customerId}` | Retrieves all addresses of a customer | `/customeraddresses/customer/8` | JSON array of CustomerAddress objects (200 OK) |
| POST | `/customeraddresses` | Adds a new customer address | See example below | JSON CustomerAddress object (201 Created) |
| PUT | `/customeraddresses/{id}` | Updates a customer address | See example below | JSON CustomerAddress object (200 OK) |
| DELETE | `/customeraddresses/{id}` | Deletes a customer address | `/customeraddresses/100002` | Empty response (204 No Content) |

#### Example response: `GET /customeraddresses/100002`

```json
{
  "city": "Helsinki",
  "country": "Finland",
  "customerId": 100010,
  "id": 100002,
  "postalCode": "00100",
  "streetAddress": "Mannerheimintie 20"
}
```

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

### Product management

| HTTP method | Endpoint | Description | Example | Response format |
|---|---|---|---|---|
| GET | `/products` | Retrieves all products | `/products` | JSON array of Product objects (200 OK) |
| GET | `/products/{id}` | Retrieves a product by ID | `/products/5` | JSON Product object (200 OK; see response example below) |
| GET | `/products/category/{categoryId}` | Retrieves products in a category | `/products/category/2` | JSON array of Product objects (200 OK) |
| GET | `/products/supplier/{supplierId}` | Retrieves products from a supplier | `/products/supplier/3` | JSON array of Product objects (200 OK) |
| GET | `/products?stockQuantity={quantity}&operator={operator}` | Filters products by stock quantity | `/products?stockQuantity=21&operator=lt` | JSON array of Product objects (200 OK) |
| POST | `/products` | Adds a new product | See example below | JSON Product object (201 Created) |
| PUT | `/products/{id}` | Updates a product | See example below | JSON Product object (200 OK) |
| DELETE | `/products/{id}` | Deletes a product | `/products/5` | Empty response (204 No Content) |

#### Example response: `GET /products/5`

```json
{
  "category": {
    "description": "Urheiluvälineet, pelit ja vapaa-ajan tuotteet",
    "id": 10,
    "name": "Urheilu & vapaa-aika"
  },
  "description": "Budget land city easy much do reality east sell fund.",
  "id": 5,
  "name": "Lite Bug 867",
  "price": 709.1,
  "stockQuantity": 421,
  "supplier": {
    "contactName": "Karin Andersson",
    "email": "karin.andersson@borealis.se",
    "id": 33,
    "name": "Borealis AB",
    "phone": "0406587432"
  }
}
```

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
| HTTP method | Endpoint | Description | Example | Response format |
|---|---|---|---|---|
| GET | `/categories` | Retrieves all categories | `/categories` | JSON array of Category objects (200 OK) |
| GET | `/categories/{id}` | Retrieves a category by ID | `/categories/3` | JSON Category object (200 OK; see example response below) |
| POST | `/categories` | Adds a new category | See example below | JSON Category object (201 Created) |
| PUT | `/categories/{id}` | Updates a category | See example below | JSON Category object (200 OK) |
| DELETE | `/categories/{id}` | Deletes a category | `/categories/11` | Empty response (204 No Content) |

#### Example response: `GET /categories/3`

```json
{
  "description": "Vaatteet ja asusteet aikuisille ja lapsille",
  "id": 3,
  "name": "Vaatteet"
}
```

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

### Supplier management

| HTTP method | Endpoint | Description | Example | Response format |
|---|---|---|---|---|
| GET | `/suppliers` | Retrieves all suppliers | `/suppliers` | JSON array of Supplier objects (200 OK) |
| GET | `/suppliers/{id}` | Retrieves a supplier by ID | `/suppliers/1` | JSON Supplier object (200 OK; see response example below) |
| POST | `/suppliers` | Adds a new supplier | See example below | JSON Supplier object (201 Created) |
| PUT | `/suppliers/{id}` | Updates a supplier | See example below | JSON Supplier object (200 OK) |
| DELETE | `/suppliers/{id}` | Deletes a supplier | `/suppliers/101` | Empty response (204 No Content) |

#### Example response: `GET /suppliers/1`

```json
{
  "contactName": "Mia Manninen",
  "email": "mia.manninen@polarelec.fi",
  "id": 1,
  "name": "Polar Electronics Oy",
  "phone": "0401001000"
}
```

#### Create a supplier

```http
POST /suppliers
Content-Type: application/json

{
  "name": "Test Supplier",
  "contactName": "Test Contact",
  "phone": "0401234567",
  "email": "test@supplier.com"
}
```

#### Update a supplier
```http
PUT /suppliers/1
Content-Type: application/json

{
  "name": "Updated Supplier",
  "contactName": "Updated Contact",
  "phone": "0407654321",
  "email": "updated@supplier.com"
}
```

### SupplierAddress management

| HTTP method | Endpoint | Description | Example | Response format |
|---|---|---|---|---|
| GET | `/supplieraddresses/{id}` | Retrieves a supplier address by ID | `/supplieraddresses/1` | JSON SupplierAddress object (200 OK; see response example below) |
| GET | `/supplieraddresses/supplier/{supplierId}` | Retrieves all addresses of a supplier | `/supplieraddresses/supplier/1` | JSON array of SupplierAddress objects (200 OK) |
| POST | `/supplieraddresses` | Adds a new supplier address | See example below | JSON SupplierAddress object (201 Created) |
| PUT | `/supplieraddresses/{id}` | Updates a supplier address | See example below | JSON SupplierAddress object (200 OK) |
| DELETE | `/supplieraddresses/{id}` | Deletes a supplier address | `/supplieraddresses/101` | Empty response (204 No Content) |

#### Example response: `GET /supplieraddresses/1`

```json
{
  "city": "Rovaniemi",
  "country": "Suomi",
  "id": 1,
  "postalCode": "96400",
  "streetAddress": "Kairatie 5",
  "supplierId": 1
}
```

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
```http
PUT /supplieraddresses/101
Content-Type: application/json

{
  "supplierId": 1,
  "streetAddress": "Updated Supplier Address 10",
  "postalCode": "00100",
  "city": "Helsinki",
  "country": "Finland"
}
```

### Order management

| HTTP method | Endpoint                               | Description                           | Example                            | Response format |
| ----------- | -------------------------------------- | ------------------------------------- | ---------------------------------- | --------------- |
| GET         | `/orders`                              | Retrieves all orders                  | `/orders`                          | JSON array of Order objects (200 OK) |
| GET         | `/orders/{id}`                         | Retrieves an order by ID              | `/orders/2`                        | JSON Order object (200 OK; see response example below) |
| GET         | `/orders/customer/{customerId}`        | Retrieves all orders of a customer    | `/orders/customer/2`               | JSON array of Order objects (200 OK) |
| GET         | `/orders/order-date/{orderDate}`       | Retrieves orders by order date        | `/orders/order-date/2025-04-21`    | JSON array of Order objects (200 OK) |
| GET         | `/orders/delivery-date/{deliveryDate}` | Retrieves orders by delivery date     | `/orders/delivery-date/2025-04-21` | JSON array of Order objects (200 OK) |
| GET         | `/orders/status/{status}`              | Retrieves orders by status            | `/orders/status/new`               | JSON array of Order objects (200 OK) |
| GET         | `/orders/{id}/status-history`          | Retrieves an order's status history   | `/orders/2/status-history`         | JSON array of OrderStatusHistory objects (200 OK) |
| POST        | `/orders`                              | Creates a new order                   | See example below                  | JSON Order object (201 Created) |
| PUT         | `/orders/{id}`                         | Updates the status of an order        | See example below                  | JSON Order object (200 OK) |

#### Example response: `GET /orders/2`

```json
{
  "customerId": 100012,
  "deliveryDate": null,
  "id": 200002,
  "orderDate": "2026-09-24T12:36:32",
  "shippingAddressId": 1,
  "status": "CANCELLED"
}
```

#### Get orders by status

The status can be `new`, `shipped` or `cancelled`.

#### Get an order's status history

Returns the order's status changes in chronological order. Each entry includes the previous status (`oldStatus`), the new status (`newStatus`) and when it changed (`changedAt`).

```http
GET /orders/2/status-history
```

#### Create a new order

Only `customerId` and `shippingAddressId` are needed when creating a new order. The order date is set automatically and the default status is `NEW`.

```http
POST /orders
Content-Type: application/json

{
  "customerId": 100012,
  "shippingAddressId": 1
}
```

#### Update an order status

The request body contains the new status as a JSON string. The status can be `new`, `shipped` or `cancelled`.

```http
PUT /orders/200003
Content-Type: application/json

"shipped"
```

### Order item management

| HTTP method | Endpoint                          | Description                          | Example            | Response format |
| ----------- | --------------------------------- | ------------------------------------ | ------------------ | --------------- |
| GET         | `/orderitems/{orderId}`           | Retrieves all order items of an order | `/orderitems/2`    | JSON array of OrderItem objects (200 OK; see response example below) |
| POST        | `/orderitems`                     | Creates a new order item             | See example below  | JSON OrderItem object (201 Created) |

#### Example response: `GET /orderitems/2`

```json
[
    {
    "orderId": 2,
    "productId": 199,
    "quantity": 5,
    "unitPrice": 127.84
  },
  {
    "orderId": 2,
    "productId": 339,
    "quantity": 1,
    "unitPrice": 971.83
  }
]
```

#### Create a new order item

```http
POST http://localhost:8081/orderitems
Content-Type: application/json

{
  "orderId": 200003,
  "productId": 1,
  "quantity": 4,
  "unitPrice": 22.54
}
```

### Sales management

| HTTP method | Endpoint                                               | Description                                    | Example                                              | Response format |
| ----------- | ------------------------------------------------------ | ---------------------------------------------- | ---------------------------------------------------- | --------------- |
| GET         | `/sales/items`                                         | Retrieves all sales summary rows               | `/sales/items`                                       | JSON array of SalesSummary objects (200 OK) |
| GET         | `/sales/items/day/{date}`                              | Retrieves sales summary rows for a day         | `/sales/items/day/2025-04-21`                        | JSON array of SalesSummary objects (200 OK; see response example below) |
| GET         | `/sales/items/month/{year}/{month}`                    | Retrieves sales summary rows for a month       | `/sales/items/month/2025/4`                          | JSON array of SalesSummary objects (200 OK) |
| GET         | `/sales/items/category/{categoryId}/month/{year}/{month}` | Retrieves a category's sales summary for a month | `/sales/items/category/1/month/2025/4`               | JSON array of SalesSummary objects (200 OK) |
| GET         | `/sales/daily-summary`                                 | Retrieves daily sales summaries for all dates  | `/sales/daily-summary`                               | JSON array of DailySalesSummary objects (200 OK) |
| GET         | `/sales/daily-summary/date/{date}`                     | Retrieves the daily sales summary for a date   | `/sales/daily-summary/date/2025-04-21`               | JSON DailySalesSummary object (200 OK) |

#### Example response: `GET /sales/daily-summary/date/2026-09-09`

```json
{
  "orderCount": 1,
  "saleDate": "2026-09-09",
  "totalItems": 6,
  "totalSales": 902.49
}
```

The `sales/items` endpoints read from the `sales_summary` view, and the `sales/daily-summary` endpoints read from the `daily_sales` table. Date format is YYYY-MM-DD.

## Testing

Manual test requests covering all API endpoint categories are provided in [requests.http](requests.http).
