# Design Patterns Task

This is a Selenium-based test automation framework built in Java using Maven. It provides automated tests for web applications, including YOPmail and GCP services.

## Features

- Page Object Model implementation for maintainable and reusable code
- Cross-browser testing support (Chrome, Firefox, Edge)
- TestNG for test management and execution
- Logging implementation with Log4j2 
- Logging api with slf4j
- WebDriverManager for automatic WebDriver management
- Environment-specific configurations (dev, qa)
- Test suites for smoke and regression testing
- Decorator pattern for click actions and logging
- Factory pattern for dynamic page object creation
- Sigleton pattern for managing the web driver

## Project Structure

```
frameworks-task/
├── .gitignore
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── data/
│   │       │   ├── InputFields.java       # Input data constants
│   │       │   └── URLs.java              # URL constants
│   │       ├── pages/
│   │       │   ├── BasePage.java          # Base class for page objects
│   │       │   ├── CalculatorPage.java    # Page object for calculator 
│   │       │   ├── HomePage.java          # Page object for GCP home page
│   │       │   ├── YOPmailPage.java       # Page object for YOPmail 
│   │       │   ├── MarketplacePage.java   # Page object to test that you can get to other pages from the HomePage
│   │   │   ├── factory/
│   │   │   │   ├── GcpCalculatorFactory.java  # Factory for GCP calculator page objects
│   │   │   │   ├── GcpHomeFactory.java        # Factory for GCP home page objects
│   │   │   │   ├── PageObjectFactory.java     # Main factory for page objects
│   │   │   │   ├── PageObjectFactoryService.java # Service for page object factories
│   │   │   │   └── YopmailFactory.java        # Factory for YOPmail page objects
│   │   │   ├── locators/
│   │   │   │   ├── LocatorsCalculatorPage.java # Locators for calculator page
│   │   │   │   ├── LocatorsHomePage.java       # Locators for home page
│   │   │   │   └── LocatorsYOPmailPage.java    # Locators for YOPmail page
│   │   │   └── waits/
│   │   │       └── Waits.java                  # Wait utilities
│   │       └── utils/
│   │           ├── DriverManager.java     # WebDriver management utility
│   │           ├── TestDataReader.java    # Test data reading utility
│   │           └── decorators/
│   │               ├── ClickAction.java           # Interface for click actions
│   │               ├── ClickActionDecorator.java  # Decorator base class
│   │               ├── ClickActionImpl.java       # Click action implementation
│   │               └── LoggingClickDecorator.java # Logging decorator for click actions
│   └── test/
│       ├── java/
│       │   ├── data/
│       │   │   └── ExpectedResults.java   # Expected test results constants
│       │   ├── tests/
│       │   │   ├── GCPTest.java           # Test class for GCP functionality
│       │   │   └── YOPmailTest.java       # Test class for YOPmail functionality
│       │   └── utils/
│       │       └── TestListener.java      # TestNG listener for test events
│       └── resources/
│           ├── dev.properties             # Development environment properties
│           ├── qa.properties              # QA environment properties
│           ├── log4j2.xml                 # Log4j configuration
│           ├── testng-regression.xml      # TestNG regression test suite
│           └── testng-smoke.xml           # TestNG smoke test suite
└── target/                               # Maven build output directory
```

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- Internet connection for WebDriverManager to download browser drivers

## Setup

1. Clone the repository:
   ```
   git clone https://autocode.git.epam.com/laura_zamora/frameworks-task.git
   cd frameworks-task
   ```

2. Install dependencies:
   ```
   mvn clean install
   ```

## Running Tests

### Smoke Tests
Run the smoke test suite:
```
mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-smoke.xml"
```

### Regression Tests
Run the regression test suite:
```
mvn test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-regression.xml"
```

### Specify Browser
By default, tests run on Edge. To specify a different browser:
```
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Specify Environment
To run tests with specific environment properties:
```
mvn test -Denvironment=dev
mvn test -Denvironment=qa
```


## Configuration

- **Browser Configuration**: Set via `-Dbrowser` system property (chrome, firefox, edge)
- **Environment Configuration**: Properties files in `src/test/resources/` for different environments
- **Logging**: Configured via `src/test/resources/log4j2.xml`
- **Test Suites**: XML files in `src/test/resources/` define test execution suites

## Dependencies

- Selenium WebDriver 4.39.0
- WebDriverManager 6.3.3
- TestNG 7.11.0
- Log4j core and api 2.25.3
- Log4j - SLF4j2 bridge 2.25.3
- SLF4j2 api 2.0.17

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if necessary
5. Run the test suite
6. Submit a pull request


