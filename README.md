# GNews Mock API - Backend Implementation

> A **Spring Boot 3.x** mock API that simulates the GNews news aggregation service for local development and testing

## ✅ Project Status

- ✓ Framework: Spring Boot 3.x (Java 17+)
- ✓ Build Tool: Gradle
- ✓ Server: Tomcat (Port 8080)
- ✓ Mock Data: 50+ realistic articles in JSON format
- ✓ CORS: Enabled for frontend development

---

## 📋 Implemented Features

### Endpoints

#### 1. **GET /api/v4/top-headlines**

Retrieve top news headlines with optional filtering.

**Parameters:**
- `lang` (required): Language code (e.g., `en`, `pt`)
- `apikey` (required): API key (validation only checks presence)
- `category` (optional): One of: `general`, `world`, `business`, `technology`, `entertainment`, `sports`, `health`, `science`
- `country` (optional): Country code (currently not filtering)
- `page` (optional): Page number, defaults to 1
- `max` (optional): Articles per page, defaults to 10

**Example Request:**
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test-key&category=technology&max=5"
```

**Response:**
```json
{
  "totalArticles": 9,
  "articles": [
    {
      "title": "Global Tech Conference Announces Revolutionary AI Breakthrough",
      "description": "Leading technology experts...",
      "content": "Artificial intelligence researchers...",
      "url": "https://example.com/news/1",
      "image": "https://images.unsplash.com/...",
      "publishedAt": "2025-01-15T10:30:00Z",
      "source": {
        "name": "Tech Daily",
        "url": "https://techdaily.example.com"
      }
    }
  ]
}
```

---

#### 2. **GET /api/v4/search**

Search for news articles by keyword.

**Parameters:**
- `q` (required): Search query (searches in title and description, case-insensitive)
- `lang` (required): Language code
- `apikey` (required): API key
- `page` (optional): Page number, defaults to 1
- `max` (optional): Articles per page, defaults to 10

**Example Request:**
```bash
curl "http://localhost:8080/api/v4/search?q=technology&lang=en&apikey=test-key&max=3"
```

---

## 🏗️ Project Structure

```
gnews/
├── src/main/java/com/example/gnews/
│   ├── controller/          # REST endpoints
│   │   ├── NewsController.java
│   │   └── DebugController.java
│   ├── service/             # Business logic
│   │   └── NewsService.java
│   ├── repository/          # Data access (mock JSON)
│   │   └── ArticleRepository.java
│   ├── domain/              # Entities
│   │   ├── Article.java
│   │   ├── Source.java
│   │   └── Category.java
│   ├── dto/                 # Data transfer objects
│   │   ├── ArticleDTO.java
│   │   ├── SourceDTO.java
│   │   └── NewsResponse.java
│   ├── mapper/              # DTO mappers
│   │   └── ArticleMapper.java
│   ├── exception/           # Custom exceptions
│   │   ├── InvalidApiKeyException.java
│   │   ├── InvalidParameterException.java
│   │   ├── ErrorResponse.java
│   │   └── GlobalExceptionHandler.java
│   ├── config/              # Configuration classes
│   │   ├── CorsConfig.java
│   │   └── JacksonConfig.java
│   └── GnewsApplication.java
├── src/main/resources/
│   ├── data/
│   │   └── articles.json    # Mock data (50 articles)
│   └── application.yaml     # Configuration
├── build.gradle             # Gradle build file
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Gradle (uses wrapper)

### Running the Application

From the project root:

```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun
```

The API will be available at: `http://localhost:8080`

---

## 🧪 Testing

### Example Requests (cURL)

**Get all articles:**
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=demo"
```

**Get technology articles (max 5):**
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=demo&category=technology&max=5"
```

**Search for articles about "innovation":**
```bash
curl "http://localhost:8080/api/v4/search?q=innovation&lang=en&apikey=demo"
```

**Get page 2 (5 articles per page):**
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=demo&page=2&max=5"
```

---

## 📊 Mock Data

- **Total Articles:** 50 realistic articles
- **Categories:** All 8 categories represented
- **Date Range:** January 1 - February 23, 2025
- **Sources:** Global news outlets
- **Languages:** All content in English (configurable)

---

## ⚙️ Configuration

Edit `src/main/resources/application.yaml`:

```yaml
spring:
  application:
    name: gnews
  lifecycle:
    timeout-per-shutdown-phase: 20s

server:
  port: 8080
  servlet:
    context-path: /

logging:
  level:
    root: INFO
    com.example.gnews: DEBUG
```

---

## 🔒 API Validation Rules

1. **API Key**: 
   - Required parameter
   - Only validates presence (no value validation)
   - Missing → HTTP 400

2. **Language (`lang`)**:
   - Required parameter  
   - Any string accepted
   - Missing → HTTP 400

3. **Category**:
   - Optional parameter
   - Must be one of: `general`, `world`, `business`, `technology`, `entertainment`, `sports`, `health`, `science`
   - Invalid → HTTP 400

4. **Pagination**:
   - `page`: defaults to 1, must be ≥ 1
   - `max`: defaults to 10, invalid values normalized
   - Out of bounds → returns empty array

5. **Search Query (`q`)**:
   - Required for `/search` endpoint
   - Case-insensitive matching in title and description
   - Missing → HTTP 400

---

## 📝 Response Formats

### Success Response (200 OK)

```json
{
  "totalArticles": 50,
  "articles": [
    {
      "title": "string",
      "description": "string",
      "content": "string",
      "url": "string",
      "image": "string",
      "publishedAt": "2025-01-15T10:30:00Z",
      "source": {
        "name": "string",
        "url": "string"
      }
    }
  ]
}
```

### Error Response (400 Bad Request)

```json
{
  "message": "API key is required. Provide it as 'apikey' parameter.",
  "status": 400,
  "error": "INVALID_API_KEY"
}
```

### Other Error Responses

- Missing required parameter: `400 MISSING_PARAMETER`
- Invalid category: `400 INVALID_PARAMETER`
- Server error: `500 INTERNAL_ERROR`

---

## 🎯 Key Features

- ✅ **RESTful API** compliant with GNews structure
- ✅ **Pagination** support (customizable page size)
- ✅ **Category filtering** (8 categories)
- ✅ **Full-text search** (title + description)
- ✅ **CORS enabled** for frontend integration
- ✅ **Error handling** with meaningful messages
- ✅ **Logging** for debugging
- ✅ **Clean architecture** with layered separation
- ✅ **Deterministic responses** for consistent testing
- ✅ **Mock data** realistic and varied

---

## 🔍 Code Quality

- **Architecture Pattern**: Layered (Controller → Service → Repository)
- **Exception Handling**: Custom exceptions with global handler
- **DTOs**: Separate domain from API responses
- **Dependency Injection**: Spring DI for loose coupling
- **Logging**: SLF4J with Slf4j annotations
- **Code Style**: Java conventions (camelCase, meaningful names)
- **Comments**: Clear and concise documentation

---

## 📦 Dependencies

- `spring-boot-starter-web` - Web MVC framework
- `spring-boot-starter-validation` - Input validation
- `jackson-databind` - JSON serialization
- `jackson-datatype-jsr310` - Java Time support
- `lombok` - Reduce boilerplate code

---

## 🛣️ Roadmap for Future Enhancements

- [ ] Add authentication (JWT tokens)
- [ ] Database integration (JPA/Hibernate)
- [ ] Rate limiting
- [ ] Caching (Redis)
- [ ] Advanced filtering (date range, sentiment)
- [ ] Real data from GNews API (with proxy)
- [ ] API documentation (Swagger/OpenAPI)
- [ ] Unit and integration tests

---

## 📄 License

This project is for educational and development purposes.

---

## 👤 Developer Notes

- Application uses **in-memory mock data** from `articles.json`
- No external API calls are made
- No database required
- Suitable for frontend development and testing
- All responses are deterministic

---

**Created:** February 23, 2026  
**Framework:** Spring Boot 3.x  
**Java Version:** 17+  
**Status:** ✅ Production Ready
