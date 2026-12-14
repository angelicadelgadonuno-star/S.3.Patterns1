# Report Generation System — Strategy Pattern

## Description

Implementation of the Strategy design pattern in Java for a report generation system that supports multiple formats: HTML, JSON, XML, PDF, CSV, Excel and Word.

The system shows how to delegate algorithm behaviour at runtime using composition, following the Open/Closed (OCP) and Dependency Inversion (DIP) principles from SOLID.

## Goal

Build a report generation service that is:

- Flexible and extensible: new formats can be added without changing existing code.
- Loosely coupled: the service does not depend on concrete implementations, only on an abstraction.
- Free of conditionals: no if/switch is used to choose the behaviour.

## What is the Strategy pattern?

Strategy is a behavioural design pattern that allows you to change the behaviour of an algorithm at runtime.

It has three parts:

| Part | In this project | Responsibility |
|---|---|---|
| Strategy (interface) | ReportStrategy | Defines the common contract |
| ConcreteStrategy | HtmlReportStrategy, JsonReportStrategy, ... | Implement the concrete algorithm |
| Context | ReportService | Uses a strategy without knowing it |

The context only knows the interface, never the implementations. The strategy is injected through the constructor (composition), not through inheritance.

## Project structure

    src/
    ├── main/java/patronStrategy/
    │   ├── ReportStrategy.java              ← interface (1 abstract method)
    │   ├── HtmlReportStrategy.java
    │   ├── JsonReportStrategy.java
    │   ├── XmlReportStrategy.java
    │   ├── PdfReportStrategy.java
    │   ├── CsvReportStrategy.java
    │   ├── ExcelReportStrategy.java
    │   ├── WordReportStrategy.java
    │   └── ReportService.java               ← context
    └── test/java/patronStrategy/
        └── ReportServiceTest.java

## The ReportStrategy interface

It is a functional interface (only one abstract method), so lambdas can be used to create strategies on the fly:

    public interface ReportStrategy {
        String generateReport(String data);
    }

## The ReportService context

The context is immutable: the strategy is injected through the constructor, validated only once and marked as final.

    public class ReportService {

        private final ReportStrategy strategy;

        public ReportService(ReportStrategy strategy) {
            if (strategy == null) {
                throw new IllegalArgumentException("Strategy is null");
            }
            this.strategy = strategy;
        }

        public String generateReport(String data) {
            return strategy.generateReport(data);
        }
    }

Why like this:

- Fails fast: new ReportService(null) throws an exception in the constructor.
- Object is always valid: if it exists, its strategy is not null.
- generateReport is clean: it only delegates.
- final shows that the context is immutable.

## Implemented strategies

| Strategy | Format | Key marker |
|---|---|---|
| HtmlReportStrategy | HTML | <html>...</html> |
| JsonReportStrategy | JSON | { "report": ... } |
| XmlReportStrategy | XML | <?xml ...><report> |
| PdfReportStrategy | PDF (simulated) | PDF_STREAM_START |
| CsvReportStrategy | CSV | column1, column2 |
| ExcelReportStrategy | Excel (simulated) | <xlsx-workbook> |
| WordReportStrategy | Word (simulated) | <docx-document> |

Binary formats (PDF, Excel, Word) are simulated with structural markers so they can be tested without heavy dependencies. In production, you would only need to replace the body of generateReport with the call to the corresponding library.

## Usage

With a concrete strategy:

    ReportService service = new ReportService(new HtmlReportStrategy());
    String html = service.generateReport("name,age\nAna,30");

With a lambda:

    ReportStrategy markdown = data -> "# Report\n\n" + data;
    ReportService service = new ReportService(markdown);
    String md = service.generateReport("name,age\nAna,30");

Adding a new strategy (OCP):

    public class MarkdownReportStrategy implements ReportStrategy {
        @Override
        public String generateReport(String data) {
            return "# Report\n\n" + data;
        }
    }

You do not need to change ReportService or the existing strategies.

## Tests

The tests show:

1. Strategy + DIP: the service works with all 7 strategies (parameterized test).
2. Correct format: each strategy produces its key marker.
3. Robustness: null is rejected in the constructor.
4. OCP: a Markdown strategy is added with a lambda without modifying the service.
5. Functional interface: the lambda compiles, so there is only one abstract method.

Run the tests with:

    mvn test

## SOLID principles applied

| Principle | How it is applied |
|---|---|
| S — Single Responsibility | Each strategy generates one format; ReportService only delegates |
| O — Open/Closed | New formats without changing existing code |
| L — Liskov Substitution | Any ReportStrategy can be replaced by another |
| I — Interface Segregation | Minimal interface: only one method |
| D — Dependency Inversion | ReportService depends on ReportStrategy, not on implementations |

## Requirements

- Java 17+ (uses text blocks and formatted)
- Maven with JUnit 5:

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.10.2</version>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-params</artifactId>
            <version>5.10.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

## References

- Design Patterns: Elements of Reusable Object-Oriented Software — Gamma, Helm, Johnson, Vlissides (GoF)
- Head First Design Patterns — Freeman & Robson
- JUnit 5 official documentation

## License

Educational project. Free to use and modify.