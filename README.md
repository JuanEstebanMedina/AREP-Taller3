# MicroSpringBoot Framework

A lightweight Spring Boot-inspired framework implemented in Java that provides automatic component scanning, annotation-based REST endpoints, and static file serving capabilities.

## Features

- Spring-like annotations (`@RestController`, `@GetMapping`, `@RequestParam`)
- Automatic component scanning for controllers
- Static file serving with content type detection
- Query parameter extraction and handling
- Support for serving binary files (images, etc.)
- Path security (prevents directory traversal)

## Getting Started

These instructions will help you get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

To run this project, you need:

- Java 8 or higher
- Maven 3.6.3 or higher
- Git (optional, for cloning the repository)

### Installing

1. Clone the repository (or download it as a ZIP file):
```bash
git clone https://github.com/JuanEstebanMedina/AREP-Taller3.git
```

2. Navigate to the project directory:
```bash
cd AREP-Taller3
```

3. Build the project using Maven:
```bash
mvn clean install
```

## Usage

### Creating a REST Controller

```java
@RestController
public class GreetingController {

    @GetMapping("/greeting")
    public static String greeting(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello " + name;
    }
}
```

### Starting the Server

```java
public class MicroSpringBoot {
    public static void main(String[] args) throws IOException, URISyntaxException {
        HttpServer.runServer(35000);
    }
}
```

The framework will automatically:
1. Scan for classes annotated with `@RestController`
2. Register methods annotated with `@GetMapping`
3. Handle request parameters using `@RequestParam`
4. Serve static files from the `public` directory

### Static Files

Place your static files in the `public` directory:
- HTML files
- CSS files
- JavaScript files
- Images (JPG, PNG, GIF, ICO)

## Project Structure

```
src/
  main/
    java/
      co.escuelaing.arep.microspringboot/
        annotations/           # Framework annotations
        httpserver/           # Core server implementation
        examples/             # Example controllers
public/                      # Static files directory
```

## API Endpoints

Access REST endpoints through the `/api` prefix:
- `http://localhost:35000/api/greeting?name=[UserName]`

Access static files directly:
- `http://localhost:35000/index.html`
- `http://localhost:35000/styles.css`
- `http://localhost:35000/img/logo.png`

## Running Tests

Execute the tests using Maven:

```bash
mvn test
```

The test suite includes:
- Controller request handling
- Static file serving
- Content type detection
- Error handling (404)

## Built With

* [Java](https://www.java.com/) - Programming language
* [Maven](https://maven.apache.org/) - Dependency Management
* [JUnit 5](https://junit.org/junit5/) - Testing Framework


## Authors

* **Juan Esteban Medina** - Universidad Escuela Colombiana de Ingeniería Julio Garavito

## License

This project is licensed under the Apache License 2.0 - see the [LICENSE](LICENSE) file for details

