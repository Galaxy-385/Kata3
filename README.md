# Kata 3 - Data Transformation to JSON

## Description

This project reads video game information from a CSV file, validates the data, transforms valid records into domain objects and generates a JSON output.

The project follows the Ports and Adapters architecture, separating the domain model, interfaces and external implementations.

## Technologies

- Java 25
- Maven
- Gson 2.15.0

## Project Structure

src/
├── main/
│   ├── java/
│   │   └── software/ulpgc/kata3/
│   │       ├── Main.java
│   │       ├── adapters/
│   │       │   ├── CsvGameReader.java
│   │       │   └── GsonJsonWriter.java
│   │       ├── domain/
│   │       │   └── model/
│   │       │       ├── Game.java
│   │       │       └── GameDataset.java
│   │       └── ports/
│   │           ├── GameReader.java
│   │           └── JsonWriter.java
│   └── resources/
│       ├── games.csv
│       └── expected-games.json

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
