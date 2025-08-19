# Weather Info for Pincode (Spring Boot)

A single REST API that returns weather information for a given **pincode** and **date**.
- Caches results in an RDBMS (H2 by default).
- Stores pincode → lat/long mapping separately.
- Optimizes external API calls by serving cached data when available.
- Testable via Postman/Swagger.

> **Note on historical data**: True historical weather from OpenWeather requires a paid endpoint. This sample fetches **current** weather and caches it against the requested date. For production, swap in the paid "timemachine" endpoint and map the response accordingly.

## Run

1. Java 17 and Maven required.
2. Set your OpenWeather API key in `src/main/resources/application.properties`:
   ```properties
   openweather.api.key=YOUR_KEY
   ```
3. Build & run:
   ```bash
   mvn spring-boot:run
   ```

## Endpoints

- `GET /api/weather?pincode=411014&for_date=2020-10-15`
- `POST /api/weather`
  ```json
  {
    "pincode": "411014",
    "forDate": "2020-10-15"
  }
  ```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:weatherdb`)

## DB Schema (JPA Entities)
- `pincode_location(pincode PK, latitude, longitude)`
- `weather_record(id PK, pincode, for_date, temperature_celsius, description, raw_json)`
  - Unique (`pincode`, `for_date`)

## Switch to MySQL (Optional)
Add MySQL connector to `pom.xml` (uncomment) and set in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/weatherdb
spring.datasource.username=root
spring.datasource.password=pass
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
```

## Notes
- Geocoding uses OpenWeather ZIP endpoint with country **IN**. Adjust if needed.
- Network errors will bubble as 500s; in production, add retries and robust error handling.
