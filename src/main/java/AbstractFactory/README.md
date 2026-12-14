# Level 2 — Abstract Factory

Java exercise about the **Abstract Factory** design pattern (creational).

---

## Requirements

- Java 17+
- Maven
- JUnit 5

---

## Problem

Create a **family of related objects** (address + phone) without the client knowing the concrete classes.

The client only knows the interfaces. To change country, change the factory.

---

## Components

- Abstract products: `Address`, `Phone`
- Abstract factory: `ContactFactory`
- Concrete factories: `SpainContactFactory`, `USAContactFactory`
- Concrete products: `SpainAddress`, `SpainPhone`, `USAAddress`, `USAPhone`
- Client: `Contact`

---

## Usage

ContactFactory spainFactory = new SpainContactFactory("Carrer Major 34", "Barcelona", "08001", "623456789");
Contact contactSpain = new Contact(spainFactory);
// Address: Carrer Major 34, 08001 Barcelona | Phone: +34 623 45 67 89

ContactFactory usaFactory = new USAContactFactory("154 5th Avenue", "New York", "NY 10001", "0987654321");
Contact contactUSA = new Contact(usaFactory);
// Address: 154 5th Avenue, New York, NY 10001 | Phone: +1 (098) 765-4321

---

## Supported Formats

| Country | Address | Phone |
|---|---|---|
| Spain | Street, ZIP City | +34 XXX XX XX XX |
| USA | Street, City, ST ZIP | +1 (XXX) XXX-XXXX |

---

## How to Run

mvn compile
mvn exec:java -Dexec.mainClass="contact.DemoContactManager"
mvn test

---

## How to Extend

Add a new country:

1. Create `FranceAddress implements Address`
2. Create `FrancePhone implements Phone`
3. Create `FranceContactFactory implements ContactFactory`
4. Do not change `Contact`, `Address`, `Phone` or `ContactFactory`

---

## SOLID Principles

- **S** — each product formats one type
- **O** — add a country = new classes, no changes to existing code
- **L** — any `ContactFactory` can replace another in `Contact`
- **I** — small interfaces: `Address`, `Phone`, `ContactFactory`
- **D** — `Contact` depends on abstractions, not concrete classes

---
