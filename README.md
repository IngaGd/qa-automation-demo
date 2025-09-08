# QA Automation Demo — Java + Selenium + TestNG

## Project Description
This project is an **automated UI testing framework** built with **Java**, **Selenium WebDriver**, **TestNG**, and **ExtentReports**.  
It was initially created as the **final project for TestDevLab QA School** and later extended for **portfolio purposes**.

The framework demonstrates:
- **UI testing** of multiple websites (GlobalSQA & JPetStore)
- **Form handling, dropdowns, and search functionality**
- **Cross-browser testing support**
- **Reporting with ExtentReports**
- **Test data management** using TestNG DataProviders

## 🛠️ Tech Stack
| **Component**    | **Technology** |
|------------------|----------------|
| Language         | Java 17+       |
| Automation Tool  | Selenium WebDriver |
| Test Framework   | TestNG         |
| Reporting        | ExtentReports  |
| Build Tool       | Maven          |
| Driver Manager   | WebDriverManager |
| Assertions       | TestNG & JUnit |
| IDE             | IntelliJ IDEA  |

### Prerequisites
Ensure you have the following installed on tour system:
- **Java 17+**
- **Maven 3.9+**
- **Chrome / Firefox / Edge** (latest versions)
- **IntelliJ IDEA** *(recommended)*

### Steps to Set up the Project
1. Clone the repository:
```bash
git clone https://github.com/IngaGd/qa-automation-demo.git
cd qa-automation-demo
2. **Install all Project Dependencies**
   Run the following Maven command in terminal root folder:
```bash
mvn clean install
```

## Running Tests
### Using Maven commands

To run all tests, execute the following command:
```bash
mvn clean test
```

### Drivers / OS-specific notes
- **macOS / Linux:** driver files **do not** have the `.exe` extension (e.g., `chromedriver`)

# Test Reports for Automated UI Test
## Viewing Report
### Report Generation
After running the automation test, Extent Reports are automatically generated.

### Locating the Report
The generated test reports are stored in the following directory:
reports
```plaintext
reports/
