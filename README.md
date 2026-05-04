# 💰 Money Management App (JavaFX)

A structured and extensible **Money Management Desktop Application** built with **JavaFX**.  
This project focuses on **clean architecture, data management, and visualization**, providing a solid foundation for real-world financial applications.

✅ **Full JavaFX GUI with Navigation & Views**  
✅ **Layered Architecture (UI → Service → Storage)**  
✅ **Transaction Tracking (Income & Expenses)**  
✅ **Data Visualization (Charts & Summaries)**  
✅ **JSON Persistence using Gson**  
✅ **Unit Testing for Services & Models**  

---

## ✨ Features

| Feature | Description |
|--------|-------------|
| 💸 Transaction Management | Add, edit, and track income & expenses |
| 🏦 Account System | Manage multiple accounts with balances |
| 🗂 Category System | Categorize transactions (Income / Expense) |
| 📊 Data Visualization | Charts for expense distribution & summaries |
| 🧭 Multi-View UI | Sidebar navigation between views |
| 💾 JSON Persistence | Data stored in local JSON files |
| 🧪 Unit Testing | Tests for services and core logic |

---

## 📂 Project Structure
```
Project
|--Data
|  |--accounts.json
|  |--categories.json
|  |--transactions.json
|--screenshots
|--src
|  |--main
|  |  |--java
|  |  |  |--Model
|  |  |  |  |--Account.java
|  |  |  |  |--Category.java
|  |  |  |  |--Transaction.java
|  |  |  |  |--TransactionType.java
|  |  |  |--Service
|  |  |  |  |--AccountService.java
|  |  |  |  |--CategoryService.java
|  |  |  |  |--StorageService.java
|  |  |  |  |--SummaryService.java
|  |  |  |  |--TransactionService.java
|  |  |  |  |--VisualizationService.java
|  |  |  |--UI
|  |  |  |  |--Components
|  |  |  |  |  |--SideBar.java
|  |  |  |  |  |--TransactionDialog.java
|  |  |  |  |  |--CategoryDiamog.java
|  |  |  |  |  |--AccountDialog.java
|  |  |  |  |  |--TransferDialog.java
|  |  |  |  |--Controllers
|  |  |  |  |  |--HomeController.java
|  |  |  |  |  |--CategoryController.java
|  |  |  |  |  |--AccountController.java
|  |  |  |  |  |--ChartController.java
|  |  |  |  |  |--SideBarController.java
|  |  |  |  |  |--TransationController.java
|  |  |  |  |--Views
|  |  |  |  |  |--HomeView.java
|  |  |  |  |  |--CategoryView.java
|  |  |  |  |  |--AccountView.java
|  |  |  |  |  |--ChartView.java
|  |  |  |  |  |--TransactionView.java
|  |  |  |  |--MainUI.java
|  |  |  |--Util
|  |  |  |  |--IdGenerator.java
|  |  |  |--Main.java
|  |  |--resources
|  |  |  |--icon.png
|  |  |  |--style.css
|  |--test
|  |  |--java
|  |  |  |--Model
|  |  |  |  |--AccountTest.java
|  |  |  |  |--CategoryTest.java
|  |  |  |  |--TransactionTest.java
|  |  |  |--Service
|  |  |  |  |--AccountServiceTest.java
|  |  |  |  |--CategoryServiceTest.java
|  |  |  |  |--TransactionServiceTest.java
|  |  |  |  |--StorageServiceTest.java
|  |  |  |  |--SummaryServiceTest.java
```
---

## 🚀 Getting Started

### **Requirements**
- Java **21+**
- Maven **3.6+**

---

### Run the Application
```bash
mvn javafx:run
```

### Run Tests
```bash
mvn test
```

### Build a portable JAR
```bash
mvn package
```

---

## 💾 Data Persistence

- Data is stored locally in JSON files:
  - `accounts.json`
  - `categories.json`
  - `transactions.json`

- Managed via:
  - `StorageService` (Gson serialization/deserialization)

---

## 📊 Visualization

- Expense distribution (Pie Chart)
- Summary calculations via `SummaryService`
- Rendering handled in `VisualizationService`

---

## 🧠 Architecture Overview

| Layer | Responsibility |
|------|----------------|
| UI (Views + Components) | Layout and visual representation |
| Controllers | Handle user interaction & UI logic |
| Services | Business logic (transactions, summaries, etc.) |
| Storage | Data persistence (JSON files) |
| Model | Core data structures |

✔ Clean separation of concerns  
✔ Easy to extend (e.g., database integration)

---

## 🧪 Testing

- Unit tests included for:
  - Models
  - Services

Location:
```
src/test/java
```

---

## 🔧 Future Improvements

- Database integration (replace JSON storage)
- Advanced analytics & charts
- User authentication system
- Data export/import (backup system)

---

## 📸 Screenshots

### Home View
![Home](screenshots/HomeView.jpg)

### Categories
![Categories](screenshots/CategoryView.jpg)

### Accounts
![Accounts](screenshots/AccountsView.jpg)

### Charts
![Charts](screenshots/GraphView.jpg)

---

## 📜 License

This project is for educational and portfolio purposes.