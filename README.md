# API Automation Testing — VOIS Interview Bonus Task

## ⚙️ Installation

### 1. Clone the repository
```bash
git clone https://github.com/el-sherbini/API-Automation-Task.git
cd API-Automation-Task
```

### 2. Install dependencies
Ensure **Java JDK 25** and **Maven** are installed.

Add dependencies in your `pom.xml`:
```xml
<dependencies>
  <dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
  </dependency>

  <dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.10.0</version>
    <scope>test</scope>
  </dependency>
</dependencies>
```

### 3. Run the tests
```bash
mvn clean test
```
or execute directly via IDE.

---

## 🧪 Test Scenarios

Tested REST API:  
🔗 [https://jsonplaceholder.typicode.com/](https://jsonplaceholder.typicode.com/)

### Requirements:
1. Get a random `postId` and print its **comments** to console.  
2. For a chosen `userId`, fetch all **album titles** and verify each title does **not exceed 300 characters**.  
3. Perform a **POST request** using the same `userId` with non-empty title/body and verify the correct response is returned.  
4. For a given `userId`, print all **todo titles** where `completed = false`.

---

## 🧱 Project Structure

```
API-Automation-Task/
│
├── pom.xml
├── testng.xml
│
├── src/
│   └── test/
│       └── java/
│           ├── base/
│           │   └── TestBase.java
│           └── tests/
│               └── APITests.java
│
└── README.md
```

**Framework Design:**  
- REST Assured + TestNG  
- Assertions for status codes & data validation  
- JSON Parsing  
- Maven for dependency management  

---

## 🧠 Skills Demonstrated
- Java (JDK 25)  
- REST Assured  
- TestNG  
- API Testing (GET, POST)  
- JSON Handling  
- Maven  

---

## 👤 Author
**Ibrahem Abdelaziz**  
Software QA Engineer – EFG Holding  
📧 Ibrahem@asd.com  
📞 6789125987
