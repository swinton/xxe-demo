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
