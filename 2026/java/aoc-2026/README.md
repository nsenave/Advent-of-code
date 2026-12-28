# Advent of code 2026 - Java implementations

## Requirements

JDK 25 or higher.

Maven is provided by the Maven wrapper included in this project.

## Run examples

To run the tests (which use the example inputs):

```shell
./mvnw test
```

## Run on your personal inputs

### Config

1. Create a `config.properties` file under `src/main/resources` (by copying `config-example.properties`).
2. Set the `inputs.folder` property to the directory holding your input files.
3. Place your personal inputs in that directory, in files named `day01.txt`, `day02.txt`, etc.

### Run

Run the `main` day classes (`Day1`, `Day2`, etc.) in your IDE, or on the command line (example for day 1):

```shell
./mvnw compile
```

```shell
java -cp target/classes fr.nsenave.aoc2026.day01.Day1
```
