
# Calculator TestNG Project

## Maven Execution Commands

### 1. Run Tests Using Maven

Executes the tests configured for the standard Maven test run.

```bash
mvn clean test
```

### 2. Run Custom TestNG Runner

Executes the TestNG suite configured in `custom_testng.xml` through `CalculatorTestRunner`.

```bash
mvn clean test-compile exec:java
```


