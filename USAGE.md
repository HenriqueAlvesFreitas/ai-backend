# GNews Mock API - Usage Examples

## Quick Start

### 1. Start the application
```bash
cd gnews
./gradlew bootRun
```

The API will be available at `http://localhost:8080/api/v4`

---

## Common Requests

### Get All Articles (First 10)
```bash
curl -X GET "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test-key"
```

### Get Technology News (Top 5)
```bash
curl -X GET "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test-key&category=technology&max=5"
```

### Get Business News from Page 2
```bash
curl -X GET "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test-key&category=business&page=2&max=5"
```

### Search for "AI"
```bash
curl -X GET "http://localhost:8080/api/v4/search?q=AI&lang=en&apikey=test-key&max=10"
```

### Search for "Innovation" (First 3 results)
```bash
curl -X GET "http://localhost:8080/api/v4/search?q=innovation&lang=en&apikey=test-key&max=3"
```

---

## Available Categories

All 8 categories can be used:

```
├── general
├── world
├── business
├── technology        ← Most articles here
├── entertainment
├── sports
├── health
└── science
```

**Example by Category:**

```bash
# Sports
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=sports&max=5"

# Science
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=science&max=5"

# Health
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=health&max=5"
```

---

## Pagination Examples

### Page 1 (Default)
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test"
# Returns articles 1-10
```

### Page 2
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&page=2&max=5"
# Returns articles 6-10
```

### Page 3
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&page=3&max=10"
# Returns articles 21-30
```

### Custom Page Size
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&max=20"
# Returns first 20 articles
```

---

## Search Features

### Case-Insensitive Search
All searches are case-insensitive:

```bash
# Both work the same:
curl "http://localhost:8080/api/v4/search?q=technology&lang=en&apikey=test"
curl "http://localhost:8080/api/v4/search?q=TECHNOLOGY&lang=en&apikey=test"
curl "http://localhost:8080/api/v4/search?q=Technology&lang=en&apikey=test"
```

### Search Common Topics
```bash
# AI/Machine Learning
curl "http://localhost:8080/api/v4/search?q=AI&lang=en&apikey=test&max=5"
curl "http://localhost:8080/api/v4/search?q=machine learning&lang=en&apikey=test&max=5"

# Climate
curl "http://localhost:8080/api/v4/search?q=climate&lang=en&apikey=test&max=5"

# Space
curl "http://localhost:8080/api/v4/search?q=space&lang=en&apikey=test&max=5"

# Sports
curl "http://localhost:8080/api/v4/search?q=championship&lang=en&apikey=test&max=5"

# Medicine
curl "http://localhost:8080/api/v4/search?q=cancer treatment&lang=en&apikey=test&max=5"
```

---

## Error Handling Examples

### Missing API Key (400 Bad Request)
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en"
# Error: API key is required
```

### Missing Language (400 Bad Request)
```bash
curl "http://localhost:8080/api/v4/top-headlines?apikey=test"
# Error: Language 'lang' is required
```

### Invalid Category (400 Bad Request)
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=invalid"
# Error: Invalid category "invalid"
```

### Missing Search Query (400 Bad Request)
```bash
curl "http://localhost:8080/api/v4/search?lang=en&apikey=test"
# Error: Search query 'q' is required
```

---

## Response Structure

```json
{
  "totalArticles": 50,
  "articles": [
    {
      "title": "Article Title",
      "description": "Short description of the article",
      "content": "Full article content",
      "url": "https://example.com/article",
      "image": "https://images.example.com/image.jpg",
      "publishedAt": "2025-01-15T10:30:00Z",
      "source": {
        "name": "Source Name",
        "url": "https://source.example.com"
      }
    }
  ]
}
```

### Field Descriptions
- `totalArticles` - Total number of articles matching the query
- `articles` - Array of articles (limited by `max` parameter)
- `title` - Article headline
- `description` - Summary text
- `content` - Full article text
- `url` - Direct link to article
- `image` - Featured image URL
- `publishedAt` - ISO 8601 timestamp
- `source.name` - News outlet name
- `source.url` - News outlet website

---

## Using with Frontend

### JavaScript/Fetch Example
```javascript
// Get top tech articles
fetch('http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=technology&max=10')
  .then(response => response.json())
  .then(data => {
    console.log('Total articles:', data.totalArticles);
    console.log('Articles:', data.articles);
  })
  .catch(error => console.error('Error:', error));
```

### JavaScript/Axios Example
```javascript
import axios from 'axios';

const getNews = async () => {
  try {
    const response = await axios.get('http://localhost:8080/api/v4/top-headlines', {
      params: {
        lang: 'en',
        apikey: 'test-key',
        category: 'technology',
        max: 10
      }
    });
    console.log(response.data.articles);
  } catch (error) {
    console.error('Error:', error);
  }
};

getNews();
```

---

## Debugging

### Check API Status
```bash
curl "http://localhost:8080/api/v4/debug/status"
# Returns: Articles loaded: 50
#          Total available: 50
```

### Check Application Logs
```bash
# Terminal output shows:
# 2026-02-23 21:49:42 - Successfully loaded 50 articles from JSON file
# 2026-02-23 21:49:44 - Started GnewsApplication in 5.869 seconds
```

### Monitor Requests in Logs
The application logs each API request with parameters:
```
2026-02-23 21:53:23 - GET /top-headlines - category=technology, lang=en, page=null, max=5
2026-02-23 21:53:23 - GET /search - q=innovation, lang=en, page=null, max=3
```

---

## Performance Notes

- All data is loaded in-memory on startup
- No external API calls
- Response time < 10ms typically
- Suitable for 100+ concurrent connections
- Thread-safe (Spring managed)

---

## Tips & Tricks

### 1. Rate Limiting Your Tests
```bash
# Test with 1-second delays
for i in {1..5}; do
  curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&page=$i&max=10"
  sleep 1
done
```

### 2. Save Responses to File
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test" > articles.json
```

### 3. Pretty Print JSON
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test" | jq .
```

### 4. Count Articles by Category
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&category=technology&max=100" | jq '.totalArticles'
```

### 5. Extract All Article Titles
```bash
curl "http://localhost:8080/api/v4/top-headlines?lang=en&apikey=test&max=50" | jq '.articles[].title'
```

---

## Compatibility

This API is designed to be **compatible with GNews API consumers**:
- ✅ Same response structure
- ✅ Same endpoint paths
- ✅ Same parameter names
- ✅ Same error formats
- ✅ Same category values

You can often swap this mock API for the real GNews API during development.

---

## Support

For issues or questions:
1. Check the logs in the terminal where `bootRun` is executing
2. Verify all required parameters are provided
3. Ensure the API key parameter is present (value doesn't matter for mock)
4. Confirm the port 8080 is not in use by another application

---

**Last Updated:** February 23, 2026
