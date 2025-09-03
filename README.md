# Minimal Web Framework

A lightweight HTTP server framework implemented in Java that allows developers to create web applications with REST endpoints and serve static files. The framework provides a simple and intuitive API similar to Spark Java.

## Features

- Lambda-based REST endpoint definition
- Static file serving (HTML, CSS, JS, images)
- Query parameter extraction
- Automatic content-type detection
- Simple routing system
- Directory path security
- Easy-to-use API for defining services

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

### Creating a Web Application

```java
public class WebApplication {
    public static void main(String[] args) throws IOException, URISyntaxException {
        // Define static files location
        staticfiles("/public");
        
        // Define REST endpoints using lambda expressions
        get("/hello", (req, res) -> "Hello " + req.getValue("name"));
        get("/pi", (req, res) -> String.valueOf(Math.PI));
        
        // Start the server
        startServer(8080);
    }
}
```

### Running the Application

1. Start the application using Maven:
```bash
mvn exec:java
```

2. The server will start on port 8080. You can access it at:
```
http://localhost:8080
```

## Usage

### Static File Serving

The server will serve static files from the `public` directory. By default, accessing the root URL will serve `index.html`.

Supported file types include:
- HTML files
- CSS files
- JavaScript files
- Images (PNG, JPG, ICO)

### API Endpoints

The server includes a basic API endpoint:

- `/api/hello?name=[yourname]`: Returns a greeting message with the provided name parameter
- `/api/pi`: Returns the value of PI

### Example

1. Access the main page at `http://localhost:8080`
2. You'll see a page with a cat image, a field to put your cat name and a button to submit
3. Upon submission, the server will respond with a greeting message

## Project Structure

- `src/main/java/escuelaing/edu/co/httpserver/`: Contains the main server framework implementation
- `public/`: Contains static files served by the server
  - `index.html`: Main webpage
  - `script.js`: Frontend JavaScript
  - `styles.css`: CSS styles
  - `img/`: Directory containing images

## Testing

The project includes automated tests to verify its functionality. The tests cover:

- Static file serving
- REST endpoint handling
- Query parameter extraction
- 404 error handling

### Running the Tests

Execute the tests using Maven:

```bash
mvn test
```


## Built With

* [Java](https://www.java.com/) - Programming language
* [Maven](https://maven.apache.org/) - Dependency Management
* [JUnit 5](https://junit.org/junit5/) - Testing Framework


## Authors

* **Juan Esteban Medina** - Universidad Escuela Colombiana de Ingeniería Julio Garavito

## License

This project is licensed under the Apache License 2.0 - see the [LICENSE](LICENSE) file for details

