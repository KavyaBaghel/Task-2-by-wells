# Financial Portfolio Management System

A Java/Maven backend domain model for financial advisory workflows.
Built as part of the Wells Fargo Software Engineering Virtual Experience (Forage).

## Overview

Models the core entities of a financial advisory platform using
object-oriented design principles and an H2 relational database.

## Entities

| Class | Description |
|---|---|
| `Advisor` | Financial advisor managing client relationships |
| `Client` | Client with linked portfolio |
| `Portfolio` | Holds investment securities for a client |
| `Security` | Individual financial instrument (stock, bond, etc.) |

## Tech Stack

- Java (OOP)
- Maven build system
- H2 in-memory relational database
- MVC-style domain architecture

## How to Run

```bash
./mvnw spring-boot:run
```

## Certificate

[Wells Fargo Software Engineering – Forage](https://www.theforage.com)
