# AA Payments – Java Developer Interview Coding Exercise

## Prerequisites
- Java 17+
- Maven 3.8+ (or use the included `./mvnw` wrapper)

## Build & Run

```bash
# Option 1 – Maven wrapper (included in project)
./mvnw clean package && java -jar target/*.jar

# Option 2 – System Maven
mvn clean package && java -jar target/*.jar

# Option 3 – Spring Boot dev mode
./mvnw spring-boot:run
```

Server starts on **port 8089**.  
Open `http://localhost:8089` in a browser to see the welcome page.

---

## Endpoints

| Method | Path            | Description                                  |
|--------|-----------------|----------------------------------------------|
| GET    | `/`             | Welcome page (HTML)                          |
| GET    | `/hello`        | Returns `"Hello World"` + anonymous user     |
| GET    | `/hello?name=X` | Returns `"Hello X"` + user details for X     |
| GET    | `/animals`      | List of all animals (mixed types)            |
| GET    | `/dogs`         | List of Dogs                                 |
| GET    | `/cats`         | List of Cats                                 |
| GET    | `/birds`        | List of Birds                                |
| GET    | `/fishes`       | List of Fish                                 |

### Example responses

**GET /hello**
```json
{
  "message": "Hello World",
  "user": {
    "id": 0, "name": "World", "username": "world",
    "email": "hello@example.com", "address": "Unknown", "phone": "N/A"
  }
}
```

**GET /hello?name=Joe**
```json
{
  "message": "Hello Joe",
  "user": {
    "id": 1, "name": "Joe Smith", "username": "jsmith",
    "email": "joe.smith@example.com",
    "address": "123 Main St, Springfield, IL 62701",
    "phone": "555-123-4567"
  }
}
```

**GET /dogs**
```json
[
  { "name": "Rex",     "age": 3, "type": "Dog" },
  { "name": "Buddy",   "age": 4, "type": "Dog" },
  { "name": "Max",     "age": 2, "type": "Dog" },
  { "name": "Charlie", "age": 7, "type": "Dog" }
]
```

### Error responses (4xx / 5xx)
All errors return a consistent JSON structure:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "The requested resource was not found: /unknown"
}
```

---

## Run Tests

```bash
./mvnw test
# or
mvn test
```

### Test coverage

| Class                  | Tests | What's covered                                          |
|------------------------|-------|---------------------------------------------------------|
| `HelloServiceTest`     | 6     | null/blank name, known names, case-insensitivity, unknown name, all fields |
| `AnimalServiceTest`    | 10    | list contents, type correctness, inheritance, field validation |
| `HelloControllerTest`  | 5     | HTTP 200, JSON fields, content-type                     |
| `AnimalControllerTest` | 9     | all 5 endpoints, empty list, field names, 404 handling  |

**Total: 30 unit/integration tests**

---

## Project Structure

```
src/
├── main/
│   ├── java/com/aa/payments/
│   │   ├── AaPaymentsApplication.java      # Spring Boot entry point
│   │   ├── controller/
│   │   │   ├── HelloController.java        # GET /hello
│   │   │   └── AnimalController.java       # GET /animals /dogs /cats /birds /fishes
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java # 4xx / 5xx handler
│   │   ├── model/
│   │   │   ├── User.java                   # id, name, username, email, address, phone
│   │   │   ├── UserResponse.java           # message + User wrapper
│   │   │   ├── Animal.java                 # base class: name, age, type
│   │   │   ├── Dog.java  (extends Animal)
│   │   │   ├── Cat.java  (extends Animal)
│   │   │   ├── Bird.java (extends Animal)
│   │   │   └── Fish.java (extends Animal)
│   │   └── service/
│   │       ├── HelloService.java           # greet(name) business logic
│   │       └── AnimalService.java          # getAnimals/getDogs/getCats/getBirds/getFishes
│   └── resources/
│       ├── application.properties          # server.port=8089
│       └── static/index.html              # welcome page
└── test/
    └── java/com/aa/payments/
        ├── controller/
        │   ├── HelloControllerTest.java
        │   └── AnimalControllerTest.java
        └── service/
            ├── HelloServiceTest.java
            └── AnimalServiceTest.java
```

---

## Design decisions

- **Port 8089** – set via `server.port=8089` in `application.properties`.
- **`HelloService.greet(name)`** – known users (Joe, Jane, Alice, Bob) are looked up case-insensitively from an in-memory map. Unknown names get a dynamically generated placeholder user so the endpoint always returns a valid `UserResponse`.
- **Animal inheritance** – `Dog`, `Cat`, `Bird`, `Fish` each call `super(name, age, type)` setting their own type string, so the type field is always accurate in JSON.
- **GlobalExceptionHandler** – catches `IllegalArgumentException` / bad params (400), `NoResourceFoundException` (404), and all other `Exception` (500), returning a consistent error JSON.
- **Controller tests** use `@WebMvcTest` + `@MockBean` (no full application context required).
- **Service tests** are plain JUnit 5 with no Spring context (fast, zero overhead).
