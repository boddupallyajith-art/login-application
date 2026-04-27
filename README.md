# Login Application - Gradle Spring Boot Project

This project contains a complete login module using Spring Boot, Spring Security, Thymeleaf, Spring Data JPA, and H2/MySQL support.

## Run

```bash
./gradlew bootRun
```

If Gradle wrapper is not available on your machine, run:

```bash
gradle bootRun
```

## URL

```text
http://localhost:8080/login
```

## Test Users

```text
admin / admin123
user / user123
```

## H2 Console

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:login_db
```

Username:

```text
sa
```

Password is blank.
