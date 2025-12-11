# PROJECT NAME
api.zippopotam.us_task

This is a Maven project for testing api.zippopotam.us using Cucumber, RestAssured, and Java. The tests are written in Gherkin format and executed using Cucumber.

# Tools
Based on the requirement, the following tools and framework were selected to create the automation framework:

- Programming Language: Java
- Build Tool: Maven
- Testing Framework: Cucumber
- API Testing: Rest Assured
- IDE - Intellij IDEA

# Design
### Folder Structure
The project has the following folders:

- `runner` folder: Contains the Cucumber runner class `CukesRunner.java`, which specifies the configuration and location of feature files and step definitions. Also contains `FailedTestRunner` class which is responsible for handling and managing failed test cases during test execution.
- `stepdefinitions` folder: Contains the step definitions class `CityandPostCodeStepDef.java`, where the step definitions are defined for the Cucumber scenarios.
- `utilities` folder: Contains the utility class `ConfigurationReader.java`, which provides methods to read configuration properties from the `configuration.properties`
- `resources` folder: Contains the feature files in Gherkin format `retrievePostCodeInfo.feature`. Also `get-json-schema-Belmont.json` file for one of the schema scenarios.
- `pom.xml` file: Contains required dependencies and plugins

#### Dependencies
The project's `pom.xml` file includes the following dependencies & plugins:
- `rest-assured` v.5.5.6
- `json-schema-validator` v.5.5.6
- `cucumber-java` v.7.29.0
- `cucumber-junit` v.7.29.0
- `rest-assured` v.5.5.6
- `maven-surefire-plugin` v.3.5.1
- `maven-cucumber-reporting` v.5.9.0
- `extentreports-cucumber7-adapter` v.1.14.0

# Development
The code implementation for the test scenarios is done in accordance with the requirements and design. The step definitions and feature files, based on the provided scenarios, are developed to cover the API test cases. Care has been taken to ensure readability, maintainability, and re-usability of the code.

In this project, a FailedTestRunner is used to record and retry failed test cases. Additionally, the maven-cucumber-reporting plugin generates an HTML report in the target folder at the end of the test run.

### Running instructions
*JDK and Maven required to run with below code*
- Download .zip file and 'Archive utility'
- navigate to root directory
```
cd C:\Path\to\Project
```

- run following command
```
mvn test
```

### Notes on Further Improvements

In addition to the API-focused tests I developed, there is a area I’d consider exploring to expand and 
improve overall coverage:

- I’d consider adding some **UI and DB check against API responses** to make sure that values retrieved and shown on the API match with UI and DB side



