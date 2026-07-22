#  Student Fee Payer & Ledger System

A modular Java Swing desktop application connected to WAMP MySQL for student fee management and financial ledger tracking.

---

##  Tech Stack
* **Language:** Java (JDK 8+)
* **GUI Framework:** Java Swing
* **Database:** MySQL (WAMP Server)
* **Connectivity:** JDBC (`mysql-connector-j`)
* **Architecture:** Layered Pattern (Config, Model, DAO, UI)

---

##  Key Features
* **Student Onboarding:** Register student details, course, and total annual fee.
* **Fee Collector:** Search dues, choose payment modes, and process receipts.
* **Overpayment Guard:** Input validation prevents payments exceeding balance.
* **ACID Transactions:** Auto-rollback ensures database integrity on failures.
* **Dynamic Ledger:** Real-time table display of total, paid, and remaining dues.

---

##  Project Structure
```text
StudentFeePayer/
├── lib/               # MySQL Connector JAR
├── src/com/feepayer/
│   ├── config/        # WAMP Database Connection
│   ├── model/         # Student & Transaction POJOs
│   ├── dao/           # SQL Queries & JDBC Methods
│   ├── ui/            # Swing Forms, Tables & Frames
│   └── Main.java      # Application Launcher
└── run.bat            # 1-Click build & execution script