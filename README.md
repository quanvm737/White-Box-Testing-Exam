# White-Box Testing Exam Project - SWT302/SWT301

Practical Exam Project on White-Box Testing for the course **SWT302 / SWT301**.

## 👤 Student Information
- **Full Name:** Vuong Minh Quan
- **Student ID:** SE204737

---

## 🛠️ Prerequisites
Before running this project, ensure you have the following installed:
- **Java JDK 17** or higher (`java -version`)
- **Apache Maven 3.8** or higher (`mvn -version`)
- Internet connection (required on the first run for Maven to download dependencies).

---

## 📂 Project Structure
```text
├── pom.xml                                    # Maven configuration (JUnit 5, JaCoCo, Pitest)
├── HUONG_DAN.txt                              # Detailed exam instructions (Vietnamese)
├── LICENSE                                    # Software License (MIT License)
├── README.md                                  # Documentation and instructions
└── src
    ├── main/java/com/swtexam
    │   └── OrderService.java                  # Business logic source code under test (DO NOT MODIFY)
    └── test/java/com/swtexam
        └── OrderServiceTest.java              # Test suites file (YOUR TASK: implement TODOs)
```

---

## 🚀 How to Run Tasks

### 📌 Task 1 & 2: Statement/Branch Coverage
To run the test suite and generate a JaCoCo coverage report:
```bash
mvn test jacoco:report
```
* **View Report:** Open `target/site/jacoco/index.html` in your web browser.
* **Goal for Task 2:** Achieve **100% Branch Coverage** on the `OrderService` class (All branches marked green).

### 📌 Task 3: Mutation Testing (PIT)
To evaluate the quality of the tests using mutation testing:
```bash
mvn test org.pitest:pitest-maven:mutationCoverage
```
* **View Report:** Open `target/pit-reports/index.html` in your web browser.
* **Goal for Task 3:** Achieve a mutation score of **75% or higher** (Kill mutants).

### 📌 Task 4: JaCoCo Coverage Check
To run integration checks, verifying that the branch coverage satisfies the minimum threshold (87.5%):
```bash
mvn verify
```
* **BUILD SUCCESS:** The branch coverage meets or exceeds the threshold (87.5%).
* **BUILD FAILURE:** The branch coverage does not meet the threshold, or there are compilation/test errors.

---

## 📜 License
This project is licensed under the [MIT License](LICENSE).
