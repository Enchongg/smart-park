# SmartPark API

A simple REST API for managing parking lots, vehicles, and parking sessions. This project was built using Spring Boot to practice backend development concepts such as REST APIs, Spring Data JPA, DTO mapping with MapStruct, and exception handling.

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database
* MapStruct
* Lombok
* Gradle

## Features

* Register and manage vehicles
* Create parking lots
* Park and unpark vehicles
* View vehicles currently parked in a parking lot
* Prevent duplicate license plates
* Prevent parking in full parking lots
* Prevent vehicles from having multiple active parking sessions
* Global exception handling
* Sample data loaded on startup

## Project Structure

```text id="bwu5v7"
src
└── main
    ├── java
    │   └── com.smartpark
    │       ├── constants
    │       ├── DTO
    │       ├── exception
    │       ├── parkinglot
    │       ├── parkingsession
    │       ├── vehicle
    │       └── Application.java
    └── resources
        ├── application.properties
        └── data.sql
docs
└── SmartPark.postman_collection.json
```

The project is organized by feature. Each package contains the classes related to that feature, such as the controller, service, repository, mapper, and entity. Refer to docs/SmartPart.postman_collection.json to import the postman collection.

## Running the Application

Clone the repository:

```bash id="bvh13z"
git clone https://github.com/Enchongg/smart-park
cd smartpark
```

Run the application:

```bash id="ms5mzy"
./gradlew bootRun
```

The application runs on:

```id="rjlwmn"
http://localhost:8080
```

## H2 Database

The application uses an H2 database with sample data loaded from `data.sql`.

H2 Console:

```id="glb6r9"
http://localhost:8080/h2-console
```

## API Endpoints

### Parking Lot
- `POST /parking-lot` - Register a parking lot
- `GET /parking-lot` - Retrieve all parking lots

### Vehicle
- `POST /vehicle` - Register a vehicle

### Parking Session
- `POST /park/checkin` - Park a vehicle
- `POST /park/checkout` - Check out a vehicle
- `GET /park/parking-lot?parkingLotId={parkingLotId}` - View all parked vehicles in a parking lot

## Sample Error Response

```json id="fqob4m"
{
  "message": {
    "status": "FAILED",
    "details": "Vehicle ABC123 has an active parking session."
  }
}
```

## Screenshots

### Dummy Data - H2 Console

<img src="docs/dummy_data.png" width="700">

### Register Parking Lot

<img src="docs/register_parking_lot.png" width="700">

### Register Vehicle

<img src="docs/register_vehicle.png" width="700">

### Park Vehicle

<img src="docs/park_vehicle.png" width="700">

### Currently Parked Vehicles

<img src="docs/currently_parked_vehicle.png" width="700">

### Checkout Vehicle

<img src="docs/checkout_vehicle.png" width="700">

### Currently Parked Vehicles After Checkout

<img src="docs/currently_parked_vehicle2.png" width="700">

### Full Parking Lot

<img src="docs/parking_lot_full_h2.png" width="700">
<img src="docs/parking_lot_full.png" width="700">

### Vehicle can park only one at a time
<img src="docs/available_spaces_before.png" width="700">
<img src="docs/available_spaces_api.png" width="700">
<img src="docs/available_spaces_after.png" width="700">
<img src="docs/vehicle_park_restriction.png" width="700">