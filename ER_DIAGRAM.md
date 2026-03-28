# Entity Relationship Diagram (ERD)

## E-Commerce Database Schema

```
┌─────────────────────┐
│       USERS         │
├─────────────────────┤
│ PK  id              │
│     username        │
│     email           │
│     password        │
│     role            │
│     created_at      │
└─────────────────────┘
         │
         │ 1
         │
         ├──────────────────────┐
         │                      │
         │ M                    │ M
         ▼                      ▼
┌─────────────────────┐  ┌─────────────────────┐
│       CART          │  │      ORDERS         │
├─────────────────────┤  ├─────────────────────┤
│ PK  id              │  │ PK  id              │
│ FK  user_id         │  │ FK  user_id         │
│ FK  product_id      │  │     order_date      │
│     quantity        │  │     total_amount    │
│     added_at        │  │     status          │
└─────────────────────┘  └─────────────────────┘
         ▲                      │
         │                      │ 1
         │ M                    │
         │                      │ M
         │                      ▼
┌─────────────────────┐  ┌─────────────────────┐
│     PRODUCTS        │  │    ORDER_ITEMS      │
├─────────────────────┤  ├─────────────────────┤
│ PK  id              │  │ PK  id              │
│     name            │  │ FK  order_id        │
│     description     │  │ FK  product_id      │
│     price           │  │     quantity        │
│     stock           │  │     price           │
│     category        │  └─────────────────────┘
│     image_url       │           ▲
│     created_at      │           │
└─────────────────────┘           │ M
         ▲                        │
         └────────────────────────┘

Legend:
PK = Primary Key
FK = Foreign Key
1  = One
M  = Many
```

## Relationships:

1. **User → Cart** (One-to-Many)
   - One user can have multiple items in cart

2. **User → Orders** (One-to-Many)
   - One user can place multiple orders

3. **Product → Cart** (One-to-Many)
   - One product can be in multiple users' carts

4. **Product → Order Items** (One-to-Many)
   - One product can be in multiple order items

5. **Order → Order Items** (One-to-Many)
   - One order contains multiple order items

## Business Rules:

- Users must register before placing orders
- Products must have stock > 0 to be added to cart
- Cart items are converted to order items when order is placed
- Order total is calculated from order items
- Product price is stored in order_items (historical pricing)
