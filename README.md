# Spring MapStruct Demo

This is a Spring Boot application demonstrating MapStruct integration.

## Prerequisites

- Java 17 (required for compilation)
- Maven 3.6+

## Building the Project

```bash
mvn clean compile
```

## Running the Application

### Recommended: Using the JAR (Most Reliable)

```bash
# Build the project
mvn clean package -DskipTests

# Run with Java 17
/Users/mac/Library/Java/JavaVirtualMachines/ms-17.0.16/Contents/Home/bin/java -jar target/spring-mapstruct-demo-0.0.1-SNAPSHOT.jar
```

Or if Java 17 is in your PATH:
```bash
mvn clean package -DskipTests
java -jar target/spring-mapstruct-demo-0.0.1-SNAPSHOT.jar
```

### Alternative: Using spring-boot:run

**Note:** `mvn spring-boot:run` may have issues detecting MapStruct-generated mapper implementations. If you encounter bean not found errors, use the JAR approach above.

```bash
mvn clean compile spring-boot:run
```

## Application Endpoints

The application runs on port **9090**:

- **GET** `http://localhost:9090/commerce/` - Get all commerce items
- **GET** `http://localhost:9090/commerce/{id}` - Get commerce item by ID
- **POST** `http://localhost:9090/commerce/` - Create a new commerce item

### Sample POST Request Body

```json
{
    "id": 1,
    "name": "Product Name",
    "price": "99.99",
    "code": "PROMO123",
    "refId": "REF001",
    "quantity": "5"
}
```

## H2 Console

Access the H2 database console at: `http://localhost:9090/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Troubleshooting

### Mapper Bean Not Found Error

If you see errors like "No qualifying bean of type CommerceMapper", try:

1. Ensure the project is compiled: `mvn clean compile`
2. Use the JAR approach instead of `spring-boot:run`
3. Check that `target/classes/com/sematec/mapstruct/mapper/CommerceMapperImpl.class` exists

### Java Version Issues

This project is configured to compile with Java 17. If you have multiple Java versions:

1. Set JAVA_HOME to Java 17:
   ```bash
   export JAVA_HOME=/Users/mac/Library/Java/JavaVirtualMachines/ms-17.0.16/Contents/Home
   ```

2. Or use the explicit Java path when running:
   ```bash
   /Users/mac/Library/Java/JavaVirtualMachines/ms-17.0.16/Contents/Home/bin/java -jar target/spring-mapstruct-demo-0.0.1-SNAPSHOT.jar
   ```

