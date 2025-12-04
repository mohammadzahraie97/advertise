# Advertisement Analytics API

A Spring Boot application for tracking advertisement impressions and clicks, providing metrics and recommendations for mobile application advertisements.

## Overview

This application processes advertisement impression and click events to help businesses:
- Track impressions and clicks across applications and countries
- Calculate revenue metrics by app and country
- Recommend top-performing advertisers based on revenue per impression

## Technology Stack

- **Java 21**
- **Spring Boot 3.3.3**
- **Maven**
- **H2 Database** (in-memory)
- **Spring Data JPA**

## Prerequisites

- Java 21 or higher
- Maven 3.6+

## Quick Start

### 1. Build the project
```bash
mvn clean install
```

### 2. Run the application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Access H2 Console (Optional)
- URL: `http://localhost:8080/api/advertisement/h2-console`
- JDBC URL: `jdbc:h2:mem:demoDB`
- Username: `sa`
- Password: `password`

## API Documentation

Base URL: `http://localhost:8080/api/advertisement`

### Impressions API

#### 1. Create Impressions (Batch)
**POST** `/impressions`

Creates multiple impression records.

**Request Body:**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "app_id": 1,
    "country_code": "US",
    "advertiser_id": 32
  },
  {
    "id": "550e8400-e29b-41d4-a716-446655440001",
    "app_id": 1,
    "country_code": "US",
    "advertiser_id": 12
  }
]
```

**Response:** `201 Created`

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/advertisement/impressions \
  -H "Content-Type: application/json" \
  -d '[
    {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "app_id": 1,
      "country_code": "US",
      "advertiser_id": 32
    }
  ]'
```

#### 2. Get All Impressions
**GET** `/impressions`

Retrieves all impression records.

**Response:** `200 OK`
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "app_id": 1,
    "country_code": "US",
    "advertiser_id": 32,
    "createDate": "2024-12-04T10:30:00"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/advertisement/impressions
```

#### 3. Get Metrics
**GET** `/impressions/metrics?appId={appId}&countryCode={countryCode}`

Calculates aggregated metrics (impressions count, clicks count, total revenue) grouped by app_id and country_code.

**Query Parameters:**
- `appId` (optional): Filter by application ID
- `countryCode` (optional): Filter by country code
- Both parameters are optional and can be used together or separately

**Response:** `200 OK`
```json
[
  {
    "app_id": 1,
    "country_code": "US",
    "impressions": 102,
    "clicks": 12,
    "revenue": 10.2
  },
  {
    "app_id": 2,
    "country_code": "GB",
    "impressions": 85,
    "clicks": 8,
    "revenue": 7.5
  }
]
```

**cURL Examples:**
```bash
# Get all metrics
curl http://localhost:8080/api/advertisement/impressions/metrics

# Filter by app_id
curl http://localhost:8080/api/advertisement/impressions/metrics?appId=1

# Filter by country_code
curl http://localhost:8080/api/advertisement/impressions/metrics?countryCode=US

# Filter by both
curl "http://localhost:8080/api/advertisement/impressions/metrics?appId=1&countryCode=US"
```

#### 4. Get Recommendations
**GET** `/impressions/recommendations?appId={appId}&countryCode={countryCode}`

Returns top 5 advertiser recommendations based on highest revenue per impression rate for each app_id and country_code combination.

**Query Parameters:**
- `appId` (optional): Filter by application ID
- `countryCode` (optional): Filter by country code
- Both parameters are optional and can be used together or separately

**Response:** `200 OK`
```json
[
  {
    "app_id": 1,
    "country_code": "US",
    "recommended_advertiser_ids": [32, 12, 45, 4, 1]
  },
  {
    "app_id": 2,
    "country_code": "GB",
    "recommended_advertiser_ids": [15, 22, 8, 33, 19]
  }
]
```

**cURL Examples:**
```bash
# Get all recommendations
curl http://localhost:8080/api/advertisement/impressions/recommendations

# Filter by app_id
curl http://localhost:8080/api/advertisement/impressions/recommendations?appId=1

# Filter by country_code
curl http://localhost:8080/api/advertisement/impressions/recommendations?countryCode=US

# Filter by both
curl "http://localhost:8080/api/advertisement/impressions/recommendations?appId=1&countryCode=US"
```

### Clicks API

#### 1. Create Clicks (Batch)
**POST** `/clicks`

Creates multiple click records associated with impressions.

**Request Body:**
```json
[
  {
    "impression_id": "550e8400-e29b-41d4-a716-446655440000",
    "revenue": 0.85
  },
  {
    "impression_id": "550e8400-e29b-41d4-a716-446655440001",
    "revenue": 1.20
  }
]
```

**Response:** `201 Created`

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/advertisement/clicks \
  -H "Content-Type: application/json" \
  -d '[
    {
      "impression_id": "550e8400-e29b-41d4-a716-446655440000",
      "revenue": 0.85
    }
  ]'
```

#### 2. Get All Clicks
**GET** `/clicks`

Retrieves all click records with their associated impression data.

**Response:** `200 OK`
```json
[
  {
    "impression": {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "app_id": 1,
      "country_code": "US",
      "advertiser_id": 32,
      "createDate": "2024-12-04T10:30:00"
    },
    "revenue": 0.85
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/advertisement/clicks
```

## Complete Workflow Example

Here's a complete example of using the API:

```bash
# 1. Create some impressions
curl -X POST http://localhost:8080/api/advertisement/impressions \
  -H "Content-Type: application/json" \
  -d '[
    {"id": "imp-001", "app_id": 1, "country_code": "US", "advertiser_id": 32},
    {"id": "imp-002", "app_id": 1, "country_code": "US", "advertiser_id": 12},
    {"id": "imp-003", "app_id": 1, "country_code": "US", "advertiser_id": 32},
    {"id": "imp-004", "app_id": 2, "country_code": "GB", "advertiser_id": 15}
  ]'

# 2. Create some clicks
curl -X POST http://localhost:8080/api/advertisement/clicks \
  -H "Content-Type: application/json" \
  -d '[
    {"impression_id": "imp-001", "revenue": 1.50},
    {"impression_id": "imp-002", "revenue": 0.85},
    {"impression_id": "imp-003", "revenue": 2.00}
  ]'

# 3. View all impressions
curl http://localhost:8080/api/advertisement/impressions

# 4. View all clicks
curl http://localhost:8080/api/advertisement/clicks

# 5. Get metrics for app 1 in US
curl "http://localhost:8080/api/advertisement/impressions/metrics?appId=1&countryCode=US"

# 6. Get recommendations for app 1 in US
curl "http://localhost:8080/api/advertisement/impressions/recommendations?appId=1&countryCode=US"
```

## Data Model

### Impression Entity
- `id` (String, PK): UUID identifying the impression
- `app_id` (Integer, required): Application identifier
- `country_code` (String, optional): 2-letter country code
- `advertiser_id` (Integer, required): Advertiser identifier
- `create_date` (LocalDateTime): Timestamp of creation

### Click Entity
- `id` (String, PK): Auto-generated UUID
- `impression_id` (String, FK, required): Reference to impression
- `revenue` (Double, required): Revenue generated from the click
- `create_date` (LocalDateTime): Timestamp of creation

### Relationships
- One Impression can have multiple Clicks (One-to-Many)

## Performance Optimizations

This application is optimized for single-instance deployment on an 8-core system:

1. **Parallel Stream Processing**: Leverages Java parallel streams to utilize all 8 CPU cores
2. **Concurrent Grouping**: Uses `groupingByConcurrent` for efficient data aggregation
3. **Optimized Queries**: JPA queries with `LEFT JOIN FETCH` to avoid N+1 problems
4. **Single-Pass Calculations**: Revenue and click metrics calculated in one iteration

## Validation

The API performs validation on all input:
- Required fields are validated (id, app_id, advertiser_id, impression_id, revenue)
- Empty request bodies are rejected
- Invalid data types return 400 Bad Request

## Error Handling

- `400 Bad Request`: Invalid input data or validation errors
- `201 Created`: Successful creation
- `200 OK`: Successful retrieval

## Development Notes

### Assumptions Made
1. Impression IDs are provided by the client (UUID format)
2. Country codes don't necessarily follow ISO 3166 standard
3. Revenue is only generated when clicks occur
4. Recommendations are based on revenue per impression rate (total revenue / impression count)
5. Top 5 advertisers are sorted by highest revenue per impression

### Future Enhancements
1. **Pagination**: Add pagination for GET endpoints with large datasets
2. **Caching**: Implement Redis/Caffeine cache for metrics and recommendations
3. **Persistent Database**: Switch from H2 to PostgreSQL/MySQL for production
4. **Batch Processing**: Add scheduled jobs for pre-calculating metrics
5. **API Documentation**: Integrate Swagger/OpenAPI for interactive API docs
6. **Monitoring**: Add Actuator endpoints and metrics collection
7. **Rate Limiting**: Implement API rate limiting
8. **Authentication**: Add OAuth2/JWT security
9. **Data Validation**: More comprehensive country code validation
10. **Async Processing**: Queue-based processing for large batch uploads
