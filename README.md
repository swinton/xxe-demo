# xxe-demo

A minimal, intentionally vulnerable Java project demonstrating **XML External Entity (XXE)** injection (CWE-611) in a realistic Spring Boot application.

This repository exists for **security research, testing, and demonstration purposes**, including evaluating Static Application Security Testing (SAST) tools such as Snyk Code.

---

## Overview

This project exposes a single HTTP endpoint that accepts XML from an HTTP request body and parses it using Java’s `DocumentBuilderFactory` with **insecure default configuration**.

The XML parser is not hardened against external entity expansion, which may allow an attacker to access unintended resources depending on runtime configuration.

This repository intentionally contains **only one security vulnerability:**

| Vulnerability | CWE | OWASP |
|---|---|---|
| XML External Entity Injection | CWE-611 | A05:2021 – Security Misconfiguration |

No other vulnerabilities are intentionally present.

---

## Vulnerable Component

The vulnerability exists in:

```
src/main/java/com/example/xxedemo/XmlParserService.java
```


Specifically:

```java
DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = dbf.newDocumentBuilder();
Document doc = builder.parse(...);
```

The parser is created without disabling:

* DOCTYPE declarations
* External entity resolution
* External DTD loading

## Project Structure

```
xxe-demo/
├── build.gradle
├── settings.gradle
└── src/main/java/com/example/xxedemo/
    ├── XxeDemoApplication.java
    ├── ParseController.java
    └── XmlParserService.java
```

## Running the Application

### Prerequisites

* Java 17+
* Gradle (or use included wrapper)

### Start the server

```shell
./gradlew bootRun
```

Server starts on:

```
http://localhost:8080
```

### Endpoint

Example benign request:

```shell
curl \
  -H "Content-Type: application/xml" \
  --data "<root>Hello World</root>" \
  http://localhost:8080/parse
```

Response:

```
Hello World
```

___

## Disclaimer

This project contains intentionally vulnerable code for research and educational purposes only.

Do not deploy this application in production environments.