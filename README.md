# Vehicle Fleet Management API

This is a RESTful API built with Spring Boot for a vehicle fleet management system. It provides real-time GPS coordinates for a list of vehicles and is designed to demonstrate fundamental backend development skills.

## Technical Stack

* **Language**: Java 21
* **Framework**: Spring Boot
* **Build Tool**: Maven Daemon (mvnd)
* **API Documentation**: Swagger UI (OpenAPI)

## Project Structure

The project follows a standard Spring Boot layered architecture:

* `controller`: Handles incoming HTTP requests and defines the API endpoints.
* `service`: Contains the core business logic for the application.
* `model`: Represents the data objects (POJOs) used in the application.

## Getting Started

### Prerequisites

* Java Development Kit (JDK) 21 or later
* Apache Maven Daemon (mvnd)

### Build and Run Instructions

1.  **Clone the repository** (if hosted on GitHub).
2.  **Navigate to the project root directory** in your terminal.
3.  **Build the project** and download all dependencies:
    ```bash
    mvnd clean install
    ```
4.  **Run the application**:
    ```bash
    mvnd spring-boot:run
    ```
The application will start on `http://localhost:8081` (or your configured port).

## API Endpoints

The API endpoints can be accessed and tested using a tool like Postman or directly from your web browser.

### 1. Get All Vehicles

Retrieves a list of all vehicles with their current mock GPS coordinates.

* **Endpoint**: `GET /api/vehicles`
* **URL**: `http://localhost:8081/api/vehicles`
* **Sample Response (JSON)**:
    ```json
    [
      {
        "id": 1,
        "name": "Truck 1",
        "latitude": 34.0522,
        "longitude": -118.2437
      },
      {
        "id": 2,
        "name": "Bus 2",
        "latitude": 40.7128,
        "longitude": -74.006
      },
      {
        "id": 3,
        "name": "Car 3",
        "latitude": 51.5074,
        "longitude": -0.1278
      }
    ]
    ```

### 2. Get a Specific Vehicle by ID

Retrieves details for a single vehicle based on its unique ID.

* **Endpoint**: `GET /api/vehicles/{id}`
* **URL**: `http://localhost:8081/api/vehicles/1`
* **Sample Response (JSON)**:
    ```json
    {
      "id": 1,
      "name": "Truck 1",
      "latitude": 34.0522,
      "longitude": -118.2437
    }
    ```

### 3. Add a New Vehicle

Adds a new vehicle to the in-memory data store. This is an optional endpoint based on the assignment.

* **Endpoint**: `POST /api/vehicles`
* **URL**: `http://localhost:8081/api/vehicles`
* **Request Body (JSON)**:
    ```json
    {
      "name": "Motorcycle 4",
      "latitude": 37.7749,
      "longitude": -122.4194
    }
    ```
* **Sample Response (JSON)**:
    ```json
    {
      "id": 4,
      "name": "Motorcycle 4",
      "latitude": 37.7749,
      "longitude": -122.4194
    }
    ```

## API Documentation

The API endpoints are documented using Swagger UI, which is accessible at the following URL:

`http://localhost:8081/swagger-ui.html`

This page provides a visual representation of all the API endpoints and allows for direct testing.


