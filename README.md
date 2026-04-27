#  Automation Testing Framework

## 📌 Project Overview

This project is an automation testing framework built using **Java, Selenium, TestNG, and Gradle**.
It is designed to automate end-to-end test scenarios for web applications with scalable and maintainable architecture.

---

## 🛠️ Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Build Tool:** Gradle
* **Design Pattern:** Page Object Model (POM)

---

## 📂 Project Structure

```
project-root/
│── src/test/java/
│   ├── testcases/        # Test classes
│   ├── pages/            # Page Object classes
│   ├── utils/            # Utility classes
│
│── src/main/java/
│
│── testng.xml            # TestNG suite file
│── build.gradle          # Gradle configuration
│── gradle.properties
│── README.md
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```
git clone https://github.com/your-username/your-repo.git
cd your-repo
```

### 2️⃣ Install Dependencies

```
./gradlew build --no-daemon
```

### 3️⃣ Run Tests

```
./gradlew test --no-daemon
```

---

## 🧪 Test Coverage

* Functional testing of web application
* UI automation scenarios
* Validation of workflows and user actions

---

## 📊 Reports

After execution, reports can be found in:

```
build/reports/tests/test/index.html
```

---

## 🚧 Challenges Faced

* Handling dynamic elements in Selenium
* Managing waits and synchronization
* Gradle daemon issues in restricted environments

---

## 💡 Key Learnings

* Implemented Page Object Model for maintainability
* Improved debugging using logs and TestNG reports
* Hands-on experience with Gradle build lifecycle

---

## 🔮 Future Enhancements

* Integrate CI/CD (GitHub Actions / Jenkins)
* Add parallel execution
* Implement API testing (RestAssured)
* Add Docker support

---

## 👨‍💻 Author

**Vaibhav Gajbhiye**
QA Engineer | Aspiring SDET

---

## ⭐ Contribute

Feel free to fork this repo and raise pull requests!

---
