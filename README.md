# OOP - Assignment 2 (Variant 6)

Real Estate domain model (`Property`, `Apartment`, `House`, `Penthouse`, `Address` composition, `Agent` aggregation).

## Project Structure
- `src/Address.java` — owned composition part with validation and `describe()`.
- `src/Agent.java` — shared aggregation object with validation and mutable state.
- `src/Property.java` — superclass with static ID generator, validation, `protected calculateBasePrice()`, `calculatePrice()`, `describe()`, `toString()`.
- `src/Apartment.java` — subclass extending `Property` with `floor` and `monthlyHoaFee`.
- `src/House.java` — subclass extending `Property` with `lotSizeSqMeters`.
- `src/Penthouse.java` — indirect subclass extending `Apartment` with `terraceAreaSqMeters`.
- `src/Main.java` — demo without `Scanner` (composition, aggregation update, `try/catch`).
- `src/PropertyTest.java` — 8 checks printing `PASS:` / `FAIL:`.

## How to Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PropertyTest
```
