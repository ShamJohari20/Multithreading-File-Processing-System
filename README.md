# Multithreading File Processing System

## Overview

The **Multithreading File Processing System** is a Java-based console application designed to process multiple text files concurrently using Java Multithreading and the ExecutorService framework.

The application scans an input directory, reads text files, performs content analysis, generates file statistics, cleans and transforms content, writes processed files to an output directory, and records all activities in a centralized log file.

This project demonstrates practical usage of:

* Object-Oriented Programming (OOP)
* Java Multithreading
* ExecutorService Thread Pool
* File Handling
* BufferedReader and BufferedWriter
* Thread-Safe Logging
* Exception Handling
* Clean Architecture and SOLID Principles

---

## Project Objectives

* Process multiple files simultaneously using threads.
* Improve performance through concurrent execution.
* Demonstrate file reading and writing operations.
* Generate useful file statistics.
* Maintain application logs.
* Follow industry-standard Java coding practices.

---

## Features

### File Reading

* Reads files from the `input` directory.
* Supports processing multiple files.
* Validates file existence.
* Handles empty files gracefully.
* Uses `BufferedReader` and `FileReader`.

### File Processing

For each file, the application:

* Counts total lines
* Counts total words
* Counts total characters
* Removes unnecessary spaces
* Converts content to uppercase
* Generates processing statistics

Example:

```text
File Name: sample1.txt
Total Lines: 120
Total Words: 1050
Total Characters: 6500
```

### File Writing

Processed content is written to the `output` directory.

Example:

```text
output/
 ├── processed_sample1.txt
 ├── processed_sample2.txt
 └── processed_sample3.txt
```

### Multithreading

Uses Java ExecutorService Thread Pool.

```java
ExecutorService executor =
        Executors.newFixedThreadPool(5);
```

Benefits:

* Improved performance
* Better resource management
* Scalable architecture
* Controlled thread creation

### Logging System

All processing activities are logged.

Example:

```text
[2026-06-07 10:30:15]
INFO : pool-1-thread-1 started processing sample1.txt

[2026-06-07 10:30:18]
INFO : sample1.txt processed successfully

[2026-06-07 10:30:19]
INFO : Output written successfully
```

Log Location:

```text
logs/application.log
```

### Thread-Safe Logging

The application uses:

```java
ReentrantLock
```

to ensure safe concurrent log writing by multiple threads.

### Processing Report

Generates a consolidated report:

```text
output/report.txt
```

Example:

```text
Processed Files : 10
Successful      : 10
Failed          : 0
Total Words     : 15000
Total Lines     : 2000
```

---

## Technologies Used

| Technology      | Purpose            |
| --------------- | ------------------ |
| Java 17         | Core Development   |
| OOP             | Application Design |
| ExecutorService | Multithreading     |
| Runnable        | Task Execution     |
| BufferedReader  | File Reading       |
| BufferedWriter  | File Writing       |
| File API        | File Management    |
| ReentrantLock   | Thread Safety      |
| Maven           | Build Management   |

---

## Project Structure

```text
MultithreadingFileProcessor/
│
├── src/
│   ├── model/
│   │   └── FileStatistics.java
│   │
│   ├── service/
│   │   └── FileProcessingService.java
│   │
│   ├── task/
│   │   └── FileProcessorTask.java
│   │
│   ├── util/
│   │   ├── FileUtil.java
│   │   └── LoggerUtil.java
│   │
│   └── Main.java
│
├── input/
│   ├── sample1.txt
│   ├── sample2.txt
│   └── sample3.txt
│
├── output/
│
├── logs/
│   └── application.log
│
├── README.md
│
└── pom.xml
```

---

## Architecture

The application follows a layered architecture.

### Model Layer

**FileStatistics**

Responsible for storing file processing statistics.

Attributes:

```java
private String fileName;
private int lineCount;
private int wordCount;
private int characterCount;
```

---

### Utility Layer

#### FileUtil

Responsible for:

* Reading files
* Writing files
* Counting words
* Counting lines
* Counting characters
* Cleaning content

#### LoggerUtil

Responsible for:

* Logging information
* Logging errors
* Thread-safe log writing

---

### Service Layer

#### FileProcessingService

Responsible for:

* Reading file content
* Processing data
* Generating statistics
* Writing processed output
* Logging activities

---

### Thread Layer

#### FileProcessorTask

Implements:

```java
Runnable
```

Responsibilities:

* Execute file processing task
* Invoke service layer
* Run independently inside thread pool

---

### Main Layer

#### Main

Responsibilities:

* Scan input directory
* Filter text files
* Create thread pool
* Submit tasks
* Await completion
* Shutdown executor service

---

## Execution Flow

```text
Application Start
        │
        ▼
Scan Input Directory
        │
        ▼
Filter .txt Files
        │
        ▼
Create ExecutorService
        │
        ▼
Submit FileProcessorTask
        │
        ▼
Read File
        │
        ▼
Process Content
        │
        ├── Count Lines
        ├── Count Words
        ├── Count Characters
        ├── Remove Extra Spaces
        └── Convert To Uppercase
        │
        ▼
Write Processed File
        │
        ▼
Generate Statistics
        │
        ▼
Write Logs
        │
        ▼
Generate Report
        │
        ▼
Shutdown Thread Pool
        │
        ▼
Application End
```

---

## Sample Input

### input/sample1.txt

```text
Java is powerful.

Multithreading improves performance.

ExecutorService manages threads efficiently.
```

---

## Sample Processed Output

### output/processed_sample1.txt

```text
JAVA IS POWERFUL.

MULTITHREADING IMPROVES PERFORMANCE.

EXECUTORSERVICE MANAGES THREADS EFFICIENTLY.
```

---

## Exception Handling

The application handles:

### FileNotFoundException

```java
catch (FileNotFoundException e)
```

### IOException

```java
catch (IOException e)
```

### InterruptedException

```java
catch (InterruptedException e)
```

### Generic Exceptions

```java
catch (Exception e)
```

This ensures robust execution and fault tolerance.

---


## Clean Code Practices

* Meaningful class names
* Meaningful method names
* Proper package structure
* Reusable utility methods
* Consistent formatting
* Layered architecture
* Exception handling best practices
* Thread-safe implementation
* JavaDoc-ready code structure

---

## How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd MultithreadingFileProcessor
```

### Compile Project

```bash
javac -d . src/**/*.java
```

### Run Application

```bash
java Main
```

---

## Expected Console Output

```text
===== Multithreading File Processing System =====

File Name: sample1.txt
Total Lines: 3
Total Words: 10
Total Characters: 95

--------------------------------

File Name: sample2.txt
Total Lines: 2
Total Words: 8
Total Characters: 60

--------------------------------

All files processed successfully.
```

---

## Future Enhancements

* File Compression Support
* CSV File Processing
* PDF File Processing
* Configurable Thread Pool Size
* GUI Dashboard
* Database Logging
* REST API Integration
* Spring Boot Migration
* Real-Time Monitoring

---

## Learning Outcomes

This project demonstrates practical understanding of:

* Java Multithreading
* ExecutorService Framework
* Concurrent Programming
* File Handling
* BufferedReader and BufferedWriter
* OOP Design Principles
* Thread Synchronization
* Logging Mechanisms
* Exception Handling
* Clean Code Practices
* Layered Architecture

---

## Author

**Developer:** Sham Johari

**Project:** Multithreading File Processing System

**Technology Stack:** Java 17, ExecutorService, File Handling, Multithreading

---

© 2026 All Rights Reserved
