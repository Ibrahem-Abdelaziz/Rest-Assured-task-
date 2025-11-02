# API Automation Testing — VOIS Interview Bonus Task

## ⚙️ Installation

### 1. Clone the repository

https://github.com/Ibrahem-Abdelaziz/Rest-Assured-task-.git

### 2. Install dependencies
Ensure **Java JDK 25** and **Maven** are installed.

Add dependencies in your "pom.xml":
xml
 <dependencies>
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.38.0</version>
        </dependency>

        <!-- https://mvnrepository.com/artifact/com.googlecode.json-simple/json-simple -->
        <dependency>
            <groupId>com.googlecode.json-simple</groupId>
            <artifactId>json-simple</artifactId>
            <version>1.1.1</version>
        </dependency>

        <!-- https://mvnrepository.com/artifact/org.testng/testng -->
        <dependency>
            <groupId>org.testng</groupId>
            <artifactId>testng</artifactId>
            <version>7.11.0</version>
            <scope>test</scope>
        </dependency>
        <!-- https://mvnrepository.com/artifact/com.geotab/java-sdk-common -->
        <dependency>
            <groupId>com.geotab</groupId>
            <artifactId>java-sdk-common</artifactId>
            <version>10.0.1</version>
        </dependency>

        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.13</version>
        </dependency>

        <!-- https://mvnrepository.com/artifact/org.json/json -->
        <dependency>
            <groupId>org.json</groupId>
            <artifactId>json</artifactId>
            <version>20250517</version>
        </dependency>
        <!-- https://mvnrepository.com/artifact/io.rest-assured/rest-assured -->
        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>rest-assured</artifactId>
            <version>5.5.6</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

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
1. Get a random "postId" and print its **comments** to console.  
2. For a chosen "userId", fetch all **album titles** and verify each title does **not exceed 300 characters**.  
3. Perform a **POST request** using the same "userId" with non-empty title/body and verify the correct response is returned.  
4. For a given "userId", print all **todo titles** where "completed = false".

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
│           ├── test/
│              └── restAssured.java        
└── README.md
```

**Framework Design:**  
- REST Assured + TestNG  
- Assertions for status codes 
- Maven for dependency management  

---

## 🧠 Skills Demonstrated
- Java (JDK 25)  
- REST Assured  
- TestNG  
- API Testing (GET, POST)  
- Maven  

---

## 👤 Author
**Ibrahem Abdelaziz**  
Software QA Engineer – EFG Holding  
📧 Ibrahemabdelaziz1298@gmail.com  
📞 01110281303
