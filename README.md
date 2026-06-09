# JavaLabsShakarneh

Java lab assignments for the course **Information Systems and Technologies**  
Student: Mohammed Shakarneh | Group: ИТ-232 | BSTU (Belgorod)

---

## Overview

Five progressive labs in a single unified project, covering core Java concepts  
from basic syntax to OOP, databases, and XML processing.

| Lab | Topic |
|-----|-------|
| Lab 1 | Java basics — conditions, loops, arrays |
| Lab 2 | Code conventions + Logging (log4j2) |
| Lab 3 | OOP — inheritance, constructors (Publication system) |
| Lab 4 | Regular expressions — IPv4/IPv6 extraction |
| Lab 5 | MySQL (JDBC) + XML (SAX/DOM) — Medicine catalog |

---

## Tech Stack

- **Java** (IntelliJ IDEA)
- **log4j2** — structured logging
- **MySQL + JDBC** — database operations
- **SAX / DOM** — XML parsing and generation
- **Regular Expressions** — pattern matching

---

## Project Structure

- `AppLauncher` — single entry point for all labs
- `IOHandler` interface — console and file input
- `DataHandler` interface — unified XML and DB operations
- Smart input parsing: extracts numbers from mixed input (`"1авы"` → `1`)

---

## How to Run

1. Clone the repo
2. Add `libs/` JARs to classpath (log4j2, mysql-connector)
3. For Lab 5: set up MySQL and update `config.properties`
4. Run `AppLauncher.java`
