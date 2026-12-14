# Kata 3 - Data Transformation to JSON

## Description

This project reads video game information from a CSV file, validates the data, transforms valid records into domain objects and generates a JSON output.

The project follows the Ports and Adapters architecture, separating the domain model, interfaces and external implementations.

## Technologies

- Java 25
- Maven
- Gson 2.15.0

## Project Structure

```text
src/
└── main/
    ├── java/
    │   └── software/ulpgc/kata3/
    │       ├── Main.java
    │       ├── adapters/
    │       │   ├── CsvGameReader.java
    │       │   └── GsonJsonWriter.java
    │       ├── domain/
    │       │   └── model/
    │       │       ├── Game.java
    │       │       └── GameDataset.java
    │       └── ports/
    │           ├── GameReader.java
    │           └── JsonWriter.java
    └── resources/
        ├── games.csv
        └── expected-games.json
```

## Architecture

### Domain

- `Game`: Represents a video game with its title, platform, release year and genre.
- `GameDataset`: Contains the source file, the total number of valid games and the collection of games.

### Ports

- `GameReader`: Defines the contract for reading and transforming input data.
- `JsonWriter`: Defines the contract for serializing a dataset into JSON.

### Adapters

- `CsvGameReader`: Reads and processes the CSV input, validating records and creating game objects.
- `GsonJsonWriter`: Uses Gson to generate formatted JSON output.

### Main

The `Main` class connects the reader and writer, executes the transformation process and displays the generated JSON.

## Data Transformation

The application performs the following steps:

1. Reads the CSV file.
2. Validates the CSV header and records.
3. Parses valid records into `Game` objects.
4. Discards records that do not meet the validation requirements.
5. Creates a `GameDataset` containing the valid games.
6. Serializes the dataset into JSON using Gson.

## Input Example

```csv
title,platform,year,genre
Minecraft,PC,2011,Sandbox
Super Mario Odyssey,Switch,2017,Platform
The Witcher 3,PC,2015,RPG
```

The actual input file contains six video game records.

## Expected Output

The generated JSON contains the source file, the number of valid games and the collection of game objects.

The complete expected output can be found in:

`src/main/resources/expected-games.json`

## Requirements

- JDK 25
- Maven

Gson 2.15.0 is included as a Maven dependency.

## How to Run

1. Clone the repository:

   `git clone https://github.com/Galaxy-385/Kata3.git`

2. Open the project in IntelliJ IDEA.
3. Make sure JDK 25 is configured.
4. Build the project using Maven:

   `mvn clean package`

5. Run the `Main` class.

## Development Iterations

The project was developed incrementally through the following stages:

1. **Domain and interfaces:** Creation of the `Game` model, `GameDataset` and the reader and writer interfaces.
2. **CSV processing:** Implementation of CSV reading, parsing and validation.
3. **JSON serialization:** Integration of the main application and implementation of JSON generation using Gson.

## Video Demonstration

[Watch the project demonstration](https://youtu.be/Kvsi4iJ1zck)
