# Library Management System
## Запуск
Запусти `LibraryApplication` — приложение поднимется на http://localhost:8080

## Эндпоинты

### Users

| Метод | URL | Тело запроса |
|---|---|---|
| POST | /users | `{"name": "...", "surname": "...", "email": "...", "role": "AUTHOR \| CLEANER \| DIRECTOR \| READER \| LIBRARIAN"}` |
| GET | /users | — |
| GET | /users/{id} | — |
| DELETE | /users/{id} | — |

### Library Items

| Метод | URL | Тело запроса |
|---|---|---|
| POST | /items | `{"type": "Book \| Magazine \| Newspaper", "title": "...", "category": "FANTASY \| DRAMA \| ROMANCE \| THRILLER \| DETECTIVE \| HORROR", "accessLevel": "PUBLIC \| CONFIDENTIAL \| STAFF", "itemStatus": "AVAILABLE \| UNAVAILABLE \| BORROWED", "publicationYear": 2020, ...}` (доп. поля зависят от `type`: `Book` — `author`, `pages`; `Magazine` — `number`; `Newspaper` — `publicationDate`) |
| GET | /items?role={Role} | Возвращает только предметы, доступные этой роли |
| GET | /items/{id}?role={Role} | — |
| DELETE | /items/{id} | — |

### Borrows

| Метод | URL | Тело запроса |
|---|---|---|
| POST | /borrows | `{"item": {...}, "user": {...}, "borrowDate": "...", "returnDate": "...", "returned": false}` |
| GET | /borrows | — |
| GET | /borrows/{id} | — |
| DELETE | /borrows/{id} | — |
C`