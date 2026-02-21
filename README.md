# 📊 Apache POI — Excel Data Handling with Java

Hands-on training for **Apache POI** — the Java library for reading and writing Microsoft Excel files. Covers reading, writing, dynamic data, utility classes, and properties file handling.

---

## 📖 Overview

This repository demonstrates how to use **Apache POI** to interact with Excel spreadsheets in Java — a critical skill for data-driven testing and test automation. Organized by training days (Day 40–41).

---

## 📚 Topics Covered

| Day | Topics | Key Classes |
|-----|--------|-------------|
| **Day 40** | Reading Excel Data, Writing Data, Dynamic Data Writing, Writing to Specific Row/Cell | `ReadingDataFromExcel`, `WriteDataintoExcel`, `WriteDynamicDataIntoExcel`, `WritingDatainSpecifRowAndCell` |
| **Day 41** | Excel Utility Class, Properties File Handling, FD Calculator, CitiBank Calculator | `ExcelUtils`, `XLUtils`, `ReadingPropertiesFile`, `FDCalculator`, `CitiBank_Calculator` |

---

## 📂 Project Structure

```
ApachePOI/
├── pom.xml                             # Maven build with Apache POI dependencies
├── src/main/java/
│   ├── day_40/                         # Excel read/write basics
│   │   ├── ReadingDataFromExcel.java
│   │   ├── WriteDataintoExcel.java
│   │   ├── WriteDynamicDataIntoExcel.java
│   │   └── WritingDatainSpecifRowAndCell.java
│   └── day_41/                         # Utility classes & real-world examples
│       ├── ExcelUtils.java
│       ├── XLUtils.java
│       ├── ReadingPropertiesFile.java
│       ├── FDCalculator.java
│       ├── CitiBank_Calculator.java
│       └── testdata/                   # Sample Excel & config files
└── test_data/                          # Test Excel files
    ├── data.xlsx
    ├── myfile.xlsx
    ├── myfile_dynamic.xlsx
    └── myfileRandom.xlsx
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| **Java** | Programming language |
| **Apache POI** | Excel file manipulation |
| **Maven** | Build & dependency management |

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 11+
- Maven 3.x

### Installation
```bash
git clone https://github.com/Shubham00117/ApachePOI.git
cd ApachePOI
mvn clean install
```

---

## 📜 License

This project is open source and available for educational purposes.
