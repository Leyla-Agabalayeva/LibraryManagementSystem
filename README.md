# Library Management System

## Running the app
Run `LibraryApplication` — the app will start on http://localhost:8080

## Endpoints

### Users
| Method | URL | Request Body |
|---|---|---|
| POST | /users | `{"name": "...", "surname": "...", "email": "...", "role": "AUTHOR \| CLEANER \| DIRECTOR \| READER \| LIBRARIAN"}` |
| GET | /users | — |
| GET | /users/{id} | — |
| DELETE | /users/{id} | — |
| PUT | /users/{id} | Same body as POST |

### Library Items
| Method | URL | Request Body |
|---|---|---|
| POST | /items | `{"type": "Book \| Magazine \| Newspaper", "title": "...", "category": "FANTASY \| DRAMA \| ROMANCE \| THRILLER \| DETECTIVE \| HORROR", "accessLevel": "PUBLIC \| CONFIDENTIAL \| STAFF", "itemStatus": "AVAILABLE \| UNAVAILABLE \| BORROWED", "publicationYear": 2020, ...}` (extra fields depend on `type`: `Book` — `author`, `pages`; `Magazine` — `number`; `Newspaper` — `publicationDate`) |
| GET | /items?role={Role} | Returns only items visible to that role |
| GET | /items/{id}?role={Role} | — |
| DELETE | /items/{id} | — |
| PUT | /items/{id} | Same body as POST |

### Borrows
| Method | URL | Request Body |
|---|---|---|
| POST | /borrows | `{"item": {"type": "...", "id": 1}, "user": {"id": 1}, "borrowDate": "...", "returnDate": "...", "returned": false}` |
| GET | /borrows | — |
| GET | /borrows/{id} | — |
| DELETE | /borrows/{id} | — |
| PUT | /borrows/{id} | Same body as POST |

## Access Rules (AccessLevel)
- `DIRECTOR` — sees everything
- `LIBRARIAN` — `PUBLIC` + `STAFF`
- other roles — `PUBLIC` only

## Borrow Logic
- When creating a `Borrow` (`POST /borrows`), the service looks up the `LibraryItem` and `User` by the given `id`s (request body only needs `{"item": {"type": "...", "id": 1}, "user": {"id": 1}, ...}`)
- If `item` is not found — `500` with message `"Item not found"`
- If `user` is not found — `500` with message `"User not found"`
- If the item's `itemStatus` is not `AVAILABLE` — `500` with message `"Item is not available"` (an already-borrowed item cannot be borrowed again)
- On successful borrow, `itemStatus` is automatically set to `BORROWED`
- On `DELETE /borrows/{id}`, the item's status is automatically restored to `AVAILABLE`

## API Documentation (Swagger)
Available at http://localhost:8080/swagger-ui.html when the app is running.